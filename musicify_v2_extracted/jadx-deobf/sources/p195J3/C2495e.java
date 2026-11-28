package p195J3;

import com.airbnb.epoxy.AbstractC10469w;
import com.apple.android.music.library2.LibraryMainContentEpoxyController;
import com.apple.android.music.model.BaseResponse;
import com.apple.android.music.pushnotifications.NotificationBroadcastReceiver;
import com.google.android.exoplayer2.offline.DownloadHelper;
import com.google.android.exoplayer2.trackselection.TrackSelector;
import p047C3.C0549w;
import p083Dh.InterfaceC0873e;
import p458W0.C7370e;
import p458W0.InterfaceC7374i;

/* JADX INFO: renamed from: J3.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2495e implements C0549w.a, InterfaceC7374i, AbstractC10469w.b, InterfaceC0873e, TrackSelector.InvalidationListener {
    /* JADX INFO: renamed from: a */
    public static String m3980a(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    /* JADX INFO: renamed from: c */
    public static StringBuilder m3981c(int i10, String str, String str2) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(i10);
        sb2.append(str2);
        return sb2;
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) throws Throwable {
        NotificationBroadcastReceiver.lambda$onReceive$0((BaseResponse) obj);
    }

    @Override // com.airbnb.epoxy.AbstractC10469w.b
    /* JADX INFO: renamed from: b */
    public int mo13b(int i10, int i11, int i12) {
        return LibraryMainContentEpoxyController.buildBannerModel$lambda$39$lambda$38(i10, i11, i12);
    }

    @Override // p458W0.InterfaceC7374i
    /* JADX INFO: renamed from: h */
    public double mo8h(double d10) {
        float[] fArr = C7370e.f24984a;
        return C7370e.m9828d(C7370e.f24987d, d10);
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        ((InterfaceC2489b) obj).getClass();
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelector.InvalidationListener
    public void onTrackSelectionsInvalidated() {
        DownloadHelper.lambda$new$0();
    }
}
