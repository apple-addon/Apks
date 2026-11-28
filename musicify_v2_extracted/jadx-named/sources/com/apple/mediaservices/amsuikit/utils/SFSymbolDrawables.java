package com.apple.mediaservices.amsuikit.utils;

import com.apple.applemediaservices.amsuikit.C15686R;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\n\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\fH\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\u000f"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/utils/SFSymbolDrawables;", "", "<init>", "()V", "xmark", "", "getXmark", "()I", "chevronBackward", "getChevronBackward", "fromString", "name", "", "fromString$AMSUIKit_release", "(Ljava/lang/String;)Ljava/lang/Integer;", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class SFSymbolDrawables {
    public static final int $stable = 0;
    public static final SFSymbolDrawables INSTANCE = new SFSymbolDrawables();
    private static final int xmark = C15686R.drawable.sf_xmark_monochrome_medium_medium;
    private static final int chevronBackward = C15686R.drawable.sf_chevron_backward_monochrome_medium_medium;

    private SFSymbolDrawables() {
    }

    public final Integer fromString$AMSUIKit_release(String name) {
        C19981l.m26525g(name, "name");
        if (name.equals("chevron.backward")) {
            return Integer.valueOf(chevronBackward);
        }
        if (name.equals("xmark")) {
            return Integer.valueOf(xmark);
        }
        return null;
    }

    public final int getChevronBackward() {
        return chevronBackward;
    }

    public final int getXmark() {
        return xmark;
    }
}
