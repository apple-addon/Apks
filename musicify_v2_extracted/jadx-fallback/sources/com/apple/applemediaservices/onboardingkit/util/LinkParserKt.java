package com.apple.applemediaservices.onboardingkit.util;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"", "text", "LFj/i;", "LGj/j;", "findLinkLocationsInText", "(Ljava/lang/String;)LFj/i;", "onboardingkit-ui_tvRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class LinkParserKt {
    public static final Fj.i<Gj.j> findLinkLocationsInText(java.lang.String r3) {
            java.lang.String r0 = "text"
            kotlin.jvm.internal.l.g(r3, r0)
            Gj.n r0 = new Gj.n
            java.lang.String r1 = "(?<![@0-9a-z?&/:.\\-])(?:[0-9a-z?&/:.\\-]+\\.)?apple\\.com[0-9a-z?&/:.\\-]*(?<!\\.)"
            Gj.q r2 = Gj.q.IGNORE_CASE
            r0.<init>(r1, r2)
            Fj.g r3 = Gj.n.c(r0, r3)
            return r3
    }
}
