package com.apple.mediaservices.amsuikit.p588ui.components;

import com.google.android.gms.internal.measurement.C17167h0;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p679hi.InterfaceC18961a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\b"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;", "", "<init>", "(Ljava/lang/String;I)V", "NotLoading", "Loading", "LoadingInLine", "Companion", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public enum ButtonLoadingState {
    NotLoading,
    Loading,
    LoadingInLine;

    private static final /* synthetic */ InterfaceC18961a $ENTRIES = C17167h0.m21477e(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0005¨\u0006\t"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState$Companion;", "", "<init>", "()V", "fromBool", "Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;", "isLoading", "", "buttonLoadingState", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public static /* synthetic */ ButtonLoadingState fromBool$default(Companion companion, boolean z10, ButtonLoadingState buttonLoadingState, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                buttonLoadingState = ButtonLoadingState.Loading;
            }
            return companion.fromBool(z10, buttonLoadingState);
        }

        public final ButtonLoadingState fromBool(boolean isLoading, ButtonLoadingState buttonLoadingState) {
            C19981l.m26525g(buttonLoadingState, "buttonLoadingState");
            return isLoading ? buttonLoadingState : ButtonLoadingState.NotLoading;
        }

        private Companion() {
        }
    }

    public static InterfaceC18961a<ButtonLoadingState> getEntries() {
        return $ENTRIES;
    }
}
