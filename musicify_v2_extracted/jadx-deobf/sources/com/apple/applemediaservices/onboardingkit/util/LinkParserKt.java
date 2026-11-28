package com.apple.applemediaservices.onboardingkit.util;

import com.google.android.exoplayer2.util.MimeTypes;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p128Fj.InterfaceC1460i;
import p149Gj.C1723n;
import p149Gj.EnumC1726q;
import p149Gj.InterfaceC1719j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u0012\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m26487d2 = {"", MimeTypes.BASE_TYPE_TEXT, "LFj/i;", "LGj/j;", "findLinkLocationsInText", "(Ljava/lang/String;)LFj/i;", "onboardingkit-ui_tvRelease"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class LinkParserKt {
    public static final InterfaceC1460i<InterfaceC1719j> findLinkLocationsInText(String text) {
        C19981l.m26525g(text, "text");
        return C1723n.m2934c(new C1723n("(?<![@0-9a-z?&/:.\\-])(?:[0-9a-z?&/:.\\-]+\\.)?apple\\.com[0-9a-z?&/:.\\-]*(?<!\\.)", EnumC1726q.IGNORE_CASE), text);
    }
}
