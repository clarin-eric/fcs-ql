// Generated from eu/clarin/sru/fcs/qlparser/lex/LexLexer.g4 by ANTLR 4.13.2
package eu.clarin.sru.fcs.qlparser.lex;
import org.antlr.v4.runtime.Lexer;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.Token;
import org.antlr.v4.runtime.TokenStream;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.misc.*;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class LexLexer extends Lexer {
	static { RuntimeMetaData.checkVersion("4.13.2", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		L_PAREN=1, R_PAREN=2, EQUAL=3, GREATER=4, LESSER=5, GREATER_EQUAL=6, LESSER_EQUAL=7, 
		NOT_EQUAL=8, EQUAL_EQUAL=9, SLASH=10, AND=11, OR=12, NOT=13, PROX=14, 
		DOT=15, QUOTED_STRING=16, SIMPLE_STRING=17, WS=18;
	public static String[] channelNames = {
		"DEFAULT_TOKEN_CHANNEL", "HIDDEN"
	};

	public static String[] modeNames = {
		"DEFAULT_MODE"
	};

	private static String[] makeRuleNames() {
		return new String[] {
			"L_PAREN", "R_PAREN", "EQUAL", "GREATER", "LESSER", "GREATER_EQUAL", 
			"LESSER_EQUAL", "NOT_EQUAL", "EQUAL_EQUAL", "SLASH", "AND", "OR", "NOT", 
			"PROX", "DOT", "QUOTED_STRING", "SIMPLE_STRING", "WS"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'('", "')'", "'='", "'>'", "'<'", "'>='", "'<='", "'<>'", "'=='", 
			"'/'", null, null, null, null, "'.'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "L_PAREN", "R_PAREN", "EQUAL", "GREATER", "LESSER", "GREATER_EQUAL", 
			"LESSER_EQUAL", "NOT_EQUAL", "EQUAL_EQUAL", "SLASH", "AND", "OR", "NOT", 
			"PROX", "DOT", "QUOTED_STRING", "SIMPLE_STRING", "WS"
		};
	}
	private static final String[] _SYMBOLIC_NAMES = makeSymbolicNames();
	public static final Vocabulary VOCABULARY = new VocabularyImpl(_LITERAL_NAMES, _SYMBOLIC_NAMES);

	/**
	 * @deprecated Use {@link #VOCABULARY} instead.
	 */
	@Deprecated
	public static final String[] tokenNames;
	static {
		tokenNames = new String[_SYMBOLIC_NAMES.length];
		for (int i = 0; i < tokenNames.length; i++) {
			tokenNames[i] = VOCABULARY.getLiteralName(i);
			if (tokenNames[i] == null) {
				tokenNames[i] = VOCABULARY.getSymbolicName(i);
			}

			if (tokenNames[i] == null) {
				tokenNames[i] = "<INVALID>";
			}
		}
	}

	@Override
	@Deprecated
	public String[] getTokenNames() {
		return tokenNames;
	}

	@Override

	public Vocabulary getVocabulary() {
		return VOCABULARY;
	}


	public LexLexer(CharStream input) {
		super(input);
		_interp = new LexerATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@Override
	public String getGrammarFileName() { return "LexLexer.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public String[] getChannelNames() { return channelNames; }

	@Override
	public String[] getModeNames() { return modeNames; }

	@Override
	public ATN getATN() { return _ATN; }

	public static final String _serializedATN =
		"\u0004\u0000\u0012c\u0006\uffff\uffff\u0002\u0000\u0007\u0000\u0002\u0001"+
		"\u0007\u0001\u0002\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004"+
		"\u0007\u0004\u0002\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007"+
		"\u0007\u0007\u0002\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b"+
		"\u0007\u000b\u0002\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e\u0002"+
		"\u000f\u0007\u000f\u0002\u0010\u0007\u0010\u0002\u0011\u0007\u0011\u0001"+
		"\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0002\u0001\u0002\u0001"+
		"\u0003\u0001\u0003\u0001\u0004\u0001\u0004\u0001\u0005\u0001\u0005\u0001"+
		"\u0005\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0007\u0001\u0007\u0001"+
		"\u0007\u0001\b\u0001\b\u0001\b\u0001\t\u0001\t\u0001\n\u0001\n\u0001\n"+
		"\u0001\n\u0001\u000b\u0001\u000b\u0001\u000b\u0001\f\u0001\f\u0001\f\u0001"+
		"\f\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\u000e\u0001\u000e\u0001"+
		"\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0005\u000fT\b\u000f\n\u000f"+
		"\f\u000fW\t\u000f\u0001\u000f\u0001\u000f\u0001\u0010\u0004\u0010\\\b"+
		"\u0010\u000b\u0010\f\u0010]\u0001\u0011\u0001\u0011\u0001\u0011\u0001"+
		"\u0011\u0000\u0000\u0012\u0001\u0001\u0003\u0002\u0005\u0003\u0007\u0004"+
		"\t\u0005\u000b\u0006\r\u0007\u000f\b\u0011\t\u0013\n\u0015\u000b\u0017"+
		"\f\u0019\r\u001b\u000e\u001d\u000f\u001f\u0010!\u0011#\u0012\u0001\u0000"+
		"\u000b\u0002\u0000AAaa\u0002\u0000NNnn\u0002\u0000DDdd\u0002\u0000OOo"+
		"o\u0002\u0000RRrr\u0002\u0000TTtt\u0002\u0000PPpp\u0002\u0000XXxx\u0002"+
		"\u0000\"\"\\\\\b\u0000\t\n\r\r  \"\"()//<>\\\\\u0003\u0000\t\n\r\r  e"+
		"\u0000\u0001\u0001\u0000\u0000\u0000\u0000\u0003\u0001\u0000\u0000\u0000"+
		"\u0000\u0005\u0001\u0000\u0000\u0000\u0000\u0007\u0001\u0000\u0000\u0000"+
		"\u0000\t\u0001\u0000\u0000\u0000\u0000\u000b\u0001\u0000\u0000\u0000\u0000"+
		"\r\u0001\u0000\u0000\u0000\u0000\u000f\u0001\u0000\u0000\u0000\u0000\u0011"+
		"\u0001\u0000\u0000\u0000\u0000\u0013\u0001\u0000\u0000\u0000\u0000\u0015"+
		"\u0001\u0000\u0000\u0000\u0000\u0017\u0001\u0000\u0000\u0000\u0000\u0019"+
		"\u0001\u0000\u0000\u0000\u0000\u001b\u0001\u0000\u0000\u0000\u0000\u001d"+
		"\u0001\u0000\u0000\u0000\u0000\u001f\u0001\u0000\u0000\u0000\u0000!\u0001"+
		"\u0000\u0000\u0000\u0000#\u0001\u0000\u0000\u0000\u0001%\u0001\u0000\u0000"+
		"\u0000\u0003\'\u0001\u0000\u0000\u0000\u0005)\u0001\u0000\u0000\u0000"+
		"\u0007+\u0001\u0000\u0000\u0000\t-\u0001\u0000\u0000\u0000\u000b/\u0001"+
		"\u0000\u0000\u0000\r2\u0001\u0000\u0000\u0000\u000f5\u0001\u0000\u0000"+
		"\u0000\u00118\u0001\u0000\u0000\u0000\u0013;\u0001\u0000\u0000\u0000\u0015"+
		"=\u0001\u0000\u0000\u0000\u0017A\u0001\u0000\u0000\u0000\u0019D\u0001"+
		"\u0000\u0000\u0000\u001bH\u0001\u0000\u0000\u0000\u001dM\u0001\u0000\u0000"+
		"\u0000\u001fO\u0001\u0000\u0000\u0000![\u0001\u0000\u0000\u0000#_\u0001"+
		"\u0000\u0000\u0000%&\u0005(\u0000\u0000&\u0002\u0001\u0000\u0000\u0000"+
		"\'(\u0005)\u0000\u0000(\u0004\u0001\u0000\u0000\u0000)*\u0005=\u0000\u0000"+
		"*\u0006\u0001\u0000\u0000\u0000+,\u0005>\u0000\u0000,\b\u0001\u0000\u0000"+
		"\u0000-.\u0005<\u0000\u0000.\n\u0001\u0000\u0000\u0000/0\u0005>\u0000"+
		"\u000001\u0005=\u0000\u00001\f\u0001\u0000\u0000\u000023\u0005<\u0000"+
		"\u000034\u0005=\u0000\u00004\u000e\u0001\u0000\u0000\u000056\u0005<\u0000"+
		"\u000067\u0005>\u0000\u00007\u0010\u0001\u0000\u0000\u000089\u0005=\u0000"+
		"\u00009:\u0005=\u0000\u0000:\u0012\u0001\u0000\u0000\u0000;<\u0005/\u0000"+
		"\u0000<\u0014\u0001\u0000\u0000\u0000=>\u0007\u0000\u0000\u0000>?\u0007"+
		"\u0001\u0000\u0000?@\u0007\u0002\u0000\u0000@\u0016\u0001\u0000\u0000"+
		"\u0000AB\u0007\u0003\u0000\u0000BC\u0007\u0004\u0000\u0000C\u0018\u0001"+
		"\u0000\u0000\u0000DE\u0007\u0001\u0000\u0000EF\u0007\u0003\u0000\u0000"+
		"FG\u0007\u0005\u0000\u0000G\u001a\u0001\u0000\u0000\u0000HI\u0007\u0006"+
		"\u0000\u0000IJ\u0007\u0004\u0000\u0000JK\u0007\u0003\u0000\u0000KL\u0007"+
		"\u0007\u0000\u0000L\u001c\u0001\u0000\u0000\u0000MN\u0005.\u0000\u0000"+
		"N\u001e\u0001\u0000\u0000\u0000OU\u0005\"\u0000\u0000PQ\u0005\\\u0000"+
		"\u0000QT\u0007\b\u0000\u0000RT\b\b\u0000\u0000SP\u0001\u0000\u0000\u0000"+
		"SR\u0001\u0000\u0000\u0000TW\u0001\u0000\u0000\u0000US\u0001\u0000\u0000"+
		"\u0000UV\u0001\u0000\u0000\u0000VX\u0001\u0000\u0000\u0000WU\u0001\u0000"+
		"\u0000\u0000XY\u0005\"\u0000\u0000Y \u0001\u0000\u0000\u0000Z\\\b\t\u0000"+
		"\u0000[Z\u0001\u0000\u0000\u0000\\]\u0001\u0000\u0000\u0000][\u0001\u0000"+
		"\u0000\u0000]^\u0001\u0000\u0000\u0000^\"\u0001\u0000\u0000\u0000_`\u0007"+
		"\n\u0000\u0000`a\u0001\u0000\u0000\u0000ab\u0006\u0011\u0000\u0000b$\u0001"+
		"\u0000\u0000\u0000\u0004\u0000SU]\u0001\u0000\u0001\u0000";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}