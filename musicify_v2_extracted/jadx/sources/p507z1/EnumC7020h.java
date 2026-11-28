package p507z1;

import com.google.android.gms.internal.measurement.C4609h0;
import p169hi.a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: z1.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC7020h {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ EnumC7020h[] $VALUES;
    public static final EnumC7020h Clickable;
    public static final EnumC7020h Link;
    public static final EnumC7020h Paragraph;
    public static final EnumC7020h Span;
    public static final EnumC7020h String;
    public static final EnumC7020h Url;
    public static final EnumC7020h VerbatimTts;

    static {
        EnumC7020h enumC7020h = new EnumC7020h("Paragraph", 0);
        Paragraph = enumC7020h;
        EnumC7020h enumC7020h2 = new EnumC7020h("Span", 1);
        Span = enumC7020h2;
        EnumC7020h enumC7020h3 = new EnumC7020h("VerbatimTts", 2);
        VerbatimTts = enumC7020h3;
        EnumC7020h enumC7020h4 = new EnumC7020h("Url", 3);
        Url = enumC7020h4;
        EnumC7020h enumC7020h5 = new EnumC7020h("Link", 4);
        Link = enumC7020h5;
        EnumC7020h enumC7020h6 = new EnumC7020h("Clickable", 5);
        Clickable = enumC7020h6;
        EnumC7020h enumC7020h7 = new EnumC7020h("String", 6);
        String = enumC7020h7;
        EnumC7020h[] enumC7020hArr = {enumC7020h, enumC7020h2, enumC7020h3, enumC7020h4, enumC7020h5, enumC7020h6, enumC7020h7};
        $VALUES = enumC7020hArr;
        $ENTRIES = C4609h0.e(enumC7020hArr);
    }

    public EnumC7020h() {
        throw null;
    }

    public static EnumC7020h valueOf(String str) {
        return (EnumC7020h) Enum.valueOf(EnumC7020h.class, str);
    }

    public static EnumC7020h[] values() {
        return (EnumC7020h[]) $VALUES.clone();
    }
}
