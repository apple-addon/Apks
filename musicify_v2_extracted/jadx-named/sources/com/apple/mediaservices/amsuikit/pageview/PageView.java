package com.apple.mediaservices.amsuikit.pageview;

import ai.C8537n;
import com.apple.mediaservices.amskit.bag.Bag;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.bindings.ExpectedKt;
import com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher;
import java.net.URL;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p388Sa.C5821z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\n¨\u0006\u000b"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageView;", "", "<init>", "()V", "isSupportedURL", "", "url", "", "bag", "Lcom/apple/mediaservices/amskit/bag/Bag;", "(Ljava/lang/String;Lcom/apple/mediaservices/amskit/bag/Bag;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class PageView {
    public static final int $stable = 0;
    public static final PageView INSTANCE = new PageView();

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[URLPatternMatcher.Type.values().length];
            try {
                iArr[URLPatternMatcher.Type.Dynamic.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[URLPatternMatcher.Type.Web.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[URLPatternMatcher.Type.WebLegacy.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private PageView() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final URLPatternMatcher.Type isSupportedURL$lambda$0(URLPatternMatcher.Type it) {
        C19981l.m26525g(it, "it");
        return it;
    }

    public final Object isSupportedURL(String str, Bag bag, Continuation<? super Boolean> continuation) {
        Object value;
        boolean z10;
        Expected map = ExpectedKt.map(URLPatternMatcher.INSTANCE.match(new URL(str), bag), new C5821z(4));
        if (map instanceof Expected.Success) {
            value = ((Expected.Success) map).getValue();
        } else {
            if (!(map instanceof Expected.Failure)) {
                throw new C8537n();
            }
            ((Expected.Failure) map).getException();
            value = null;
        }
        URLPatternMatcher.Type type = (URLPatternMatcher.Type) value;
        Objects.toString(type);
        int i10 = type == null ? -1 : WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
        if (i10 != -1) {
            z10 = true;
            if (i10 != 1 && i10 != 2) {
                if (i10 != 3) {
                    throw new C8537n();
                }
                z10 = false;
            }
        } else {
            z10 = false;
        }
        return Boolean.valueOf(z10);
    }
}
