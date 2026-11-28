package com.apple.applemediaservices.onboardingkit.util;

import Fj.i;
import Gj.j;
import Gj.n;
import Gj.q;
import com.google.android.exoplayer2.util.MimeTypes;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"", MimeTypes.BASE_TYPE_TEXT, "LFj/i;", "LGj/j;", "findLinkLocationsInText", "(Ljava/lang/String;)LFj/i;", "onboardingkit-ui_tvRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class LinkParserKt {
    public static final i<j> findLinkLocationsInText(String text) {
        l.g(text, "text");
        return n.c(new n("(?<![@0-9a-z?&/:.\\-])(?:[0-9a-z?&/:.\\-]+\\.)?apple\\.com[0-9a-z?&/:.\\-]*(?<!\\.)", q.IGNORE_CASE), text);
    }
}
