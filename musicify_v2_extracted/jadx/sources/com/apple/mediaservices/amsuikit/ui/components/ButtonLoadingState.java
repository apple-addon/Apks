package com.apple.mediaservices.amsuikit.ui.components;

import com.google.android.gms.internal.measurement.C4609h0;
import kotlin.Metadata;
import kotlin.jvm.internal.C5263g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\b"}, d2 = {"Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;", "", "<init>", "(Ljava/lang/String;I)V", "NotLoading", "Loading", "LoadingInLine", "Companion", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum ButtonLoadingState {
    NotLoading,
    Loading,
    LoadingInLine;

    private static final /* synthetic */ p169hi.a $ENTRIES = C4609h0.e(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0005¨\u0006\t"}, d2 = {"Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState$Companion;", "", "<init>", "()V", "fromBool", "Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;", "isLoading", "", "buttonLoadingState", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C5263g c5263g) {
            this();
        }

        public static /* synthetic */ ButtonLoadingState fromBool$default(Companion companion, boolean z10, ButtonLoadingState buttonLoadingState, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                buttonLoadingState = ButtonLoadingState.Loading;
            }
            return companion.fromBool(z10, buttonLoadingState);
        }

        public final ButtonLoadingState fromBool(boolean isLoading, ButtonLoadingState buttonLoadingState) {
            kotlin.jvm.internal.l.g(buttonLoadingState, "buttonLoadingState");
            return isLoading ? buttonLoadingState : ButtonLoadingState.NotLoading;
        }

        private Companion() {
        }
    }

    public static p169hi.a<ButtonLoadingState> getEntries() {
        return $ENTRIES;
    }
}
