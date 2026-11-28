package com.apple.mediaservices.amskit.webcontainers;

import com.apple.android.music.common.viewmodel.FamilyViewModel;
import com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore;
import com.google.android.gms.internal.measurement.C17167h0;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import p679hi.InterfaceC18961a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\b"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/ViewAnimation;", "", "<init>", "(Ljava/lang/String;I)V", "None", FamilyViewModel.ICLOUD_VERIFICATIONTYPE_PUSH, "Pop", "Companion", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public enum ViewAnimation {
    None,
    Push,
    Pop;

    private static final /* synthetic */ InterfaceC18961a $ENTRIES = C17167h0.m21477e(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/ViewAnimation$Companion;", "", "<init>", "()V", "fromByte", "Lcom/apple/mediaservices/amskit/webcontainers/ViewAnimation;", "byte", "", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final ViewAnimation fromByte(byte b10) {
            if (b10 == AppleMediaServicesCore.ViewAnimation.none.value) {
                return ViewAnimation.None;
            }
            if (b10 == AppleMediaServicesCore.ViewAnimation.pop.value) {
                return ViewAnimation.Pop;
            }
            if (b10 == AppleMediaServicesCore.ViewAnimation.push.value) {
                return ViewAnimation.Push;
            }
            throw new IllegalStateException("animation enum type not found");
        }

        private Companion() {
        }
    }

    public static InterfaceC18961a<ViewAnimation> getEntries() {
        return $ENTRIES;
    }
}
