package p985z1;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: z1.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC25677h {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC25677h[] $VALUES;
    public static final EnumC25677h Clickable;
    public static final EnumC25677h Link;
    public static final EnumC25677h Paragraph;
    public static final EnumC25677h Span;
    public static final EnumC25677h String;
    public static final EnumC25677h Url;
    public static final EnumC25677h VerbatimTts;

    static {
        EnumC25677h enumC25677h = new EnumC25677h("Paragraph", 0);
        Paragraph = enumC25677h;
        EnumC25677h enumC25677h2 = new EnumC25677h("Span", 1);
        Span = enumC25677h2;
        EnumC25677h enumC25677h3 = new EnumC25677h("VerbatimTts", 2);
        VerbatimTts = enumC25677h3;
        EnumC25677h enumC25677h4 = new EnumC25677h("Url", 3);
        Url = enumC25677h4;
        EnumC25677h enumC25677h5 = new EnumC25677h("Link", 4);
        Link = enumC25677h5;
        EnumC25677h enumC25677h6 = new EnumC25677h("Clickable", 5);
        Clickable = enumC25677h6;
        EnumC25677h enumC25677h7 = new EnumC25677h("String", 6);
        String = enumC25677h7;
        EnumC25677h[] enumC25677hArr = {enumC25677h, enumC25677h2, enumC25677h3, enumC25677h4, enumC25677h5, enumC25677h6, enumC25677h7};
        $VALUES = enumC25677hArr;
        $ENTRIES = C17167h0.m21477e(enumC25677hArr);
    }

    public EnumC25677h() {
        throw null;
    }

    public static EnumC25677h valueOf(String str) {
        return (EnumC25677h) Enum.valueOf(EnumC25677h.class, str);
    }

    public static EnumC25677h[] values() {
        return (EnumC25677h[]) $VALUES.clone();
    }
}
