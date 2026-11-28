package J3;

import C3.C1004w;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.library2.LibraryMainContentEpoxyController;
import com.apple.android.music.model.BaseResponse;
import com.apple.android.music.pushnotifications.NotificationBroadcastReceiver;
import com.google.android.exoplayer2.offline.DownloadHelper;
import com.google.android.exoplayer2.trackselection.TrackSelector;

/* JADX INFO: renamed from: J3.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1334e implements C1004w.a, W0.i, AbstractC3245w.b, Dh.e, TrackSelector.InvalidationListener {
    public static String a(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static StringBuilder c(int i10, String str, String str2) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(i10);
        sb2.append(str2);
        return sb2;
    }

    @Override // Dh.e
    public void accept(Object obj) throws Throwable {
        NotificationBroadcastReceiver.lambda$onReceive$0((BaseResponse) obj);
    }

    @Override // com.airbnb.epoxy.AbstractC3245w.b
    public int b(int i10, int i11, int i12) {
        return LibraryMainContentEpoxyController.buildBannerModel$lambda$39$lambda$38(i10, i11, i12);
    }

    @Override // W0.i
    public double h(double d10) {
        float[] fArr = W0.e.f24662a;
        return W0.e.d(W0.e.f24665d, d10);
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        ((InterfaceC1328b) obj).getClass();
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelector.InvalidationListener
    public void onTrackSelectionsInvalidated() {
        DownloadHelper.lambda$new$0();
    }
}
