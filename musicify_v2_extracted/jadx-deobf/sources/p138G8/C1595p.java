package p138G8;

import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.music.common.C11557O;
import com.apple.android.music.common.EnumC11551N;
import com.apple.android.music.common.activity.PlayerActivity;
import com.apple.android.music.connect.activity.ConnectPostDetailPageActivity;
import com.apple.android.music.library.LibraryBaseViewModel;
import com.apple.android.music.library.fragments.LibraryDetailsPageFragment;
import com.apple.android.music.model.BaseCollectionItemView;
import com.apple.android.music.model.ConnectPostResponse;
import com.apple.android.music.playback.MediaSessionConstants;
import kotlin.jvm.internal.C19981l;
import p047C3.C0549w;
import p083Dh.InterfaceC0873e;
import p083Dh.InterfaceC0875g;
import p196J4.C2544B;
import p196J4.C2775r4;
import p196J4.C2823z4;
import p413Tf.InterfaceC6463e;
import p856rg.C22987a;
import p987z3.C25703D;
import p987z3.InterfaceC25705F;
import ug.C23528c;
import ug.InterfaceC23526a;
import ug.InterfaceC23527b;

/* JADX INFO: renamed from: G8.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1595p implements InterfaceC0873e, C0549w.a, InterfaceC6463e, InterfaceC0875g, InterfaceC23527b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5151a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f5152b;

    public /* synthetic */ C1595p(Object obj, int i10) {
        this.f5151a = i10;
        this.f5152b = obj;
    }

    @Override // ug.InterfaceC23527b
    /* JADX INFO: renamed from: a */
    public void mo2678a(InterfaceC23526a interfaceC23526a) {
        C22987a c22987a = (C22987a) this.f5152b;
        synchronized (c22987a) {
            try {
                if (c22987a.f76862b instanceof C23528c) {
                    c22987a.f76863c.add(interfaceC23526a);
                }
                c22987a.f76862b.mo2678a(interfaceC23526a);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) throws Throwable {
        Object obj2 = this.f5152b;
        switch (this.f5151a) {
            case 0:
                Throwable it = (Throwable) obj;
                C19981l.m26525g(it, "it");
                ((C1603x) obj2).m2688k("handleContainerItemDownloadComplete query operation resulted in ERROR");
                break;
            case 1:
            case 2:
            case 3:
            default:
                AbstractC10525l abstractC10525l = (AbstractC10525l) obj;
                ((int[]) obj2)[0] = abstractC10525l.getItemCount();
                abstractC10525l.release();
                break;
            case 4:
                PlayerActivity.EnumC11784m enumC11784m = PlayerActivity.f42427p1;
                Bundle bundle = new Bundle();
                bundle.putBoolean(MediaSessionConstants.COMMAND_ARGUMENT_OVERWRITE_CAST_REMOTE_QUEUE, ((Boolean) obj).booleanValue());
                ((C2544B) obj2).m4128q0(new C2775r4(MediaSessionConstants.COMMAND_OVERWRITE_CAST_REMOTE_QUEUE, bundle), bundle);
                break;
            case 5:
                ConnectPostResponse connectPostResponse = (ConnectPostResponse) obj;
                int i10 = ConnectPostDetailPageActivity.f44112W0;
                ConnectPostDetailPageActivity connectPostDetailPageActivity = (ConnectPostDetailPageActivity) obj2;
                connectPostDetailPageActivity.getClass();
                if (connectPostResponse != null && connectPostResponse.getPost() != null && connectPostResponse.getStorePlatformData() != null) {
                    connectPostDetailPageActivity.f44114T0 = connectPostResponse.getPost();
                    BaseCollectionItemView baseCollectionItemView = (BaseCollectionItemView) connectPostResponse.getStorePlatformData().get(connectPostDetailPageActivity.f44114T0.targetId);
                    if (baseCollectionItemView != null) {
                        connectPostDetailPageActivity.f44114T0.setPostItem(baseCollectionItemView);
                        connectPostDetailPageActivity.f44113S0 = baseCollectionItemView.getUrl();
                    }
                    connectPostDetailPageActivity.m16227Y0(connectPostDetailPageActivity.f44114T0);
                    break;
                }
                break;
            case 6:
                ((LibraryBaseViewModel) obj2).lambda$reinitializeLibrary$8((Throwable) obj);
                break;
            case 7:
                SwipeRefreshLayout swipeRefreshLayout = ((LibraryDetailsPageFragment.C12658a) obj2).f45054a.f45029X;
                if (swipeRefreshLayout != null) {
                    swipeRefreshLayout.setRefreshing(false);
                }
                break;
        }
    }

    @Override // p413Tf.InterfaceC6463e
    public Object apply(Object obj) {
        int i10 = this.f5151a;
        Object obj2 = this.f5152b;
        switch (i10) {
            case 2:
                C2823z4 c2823z4 = (C2823z4) obj2;
                Bitmap bitmapCreateScaledBitmap = (Bitmap) obj;
                c2823z4.getClass();
                int width = bitmapCreateScaledBitmap.getWidth();
                int i11 = c2823z4.f9268b;
                if (width > i11 || bitmapCreateScaledBitmap.getHeight() > i11) {
                    float f10 = i11;
                    float width2 = bitmapCreateScaledBitmap.getWidth();
                    float height = bitmapCreateScaledBitmap.getHeight();
                    float fMin = Math.min(f10 / width2, f10 / height);
                    bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapCreateScaledBitmap, (int) (width2 * fMin), (int) (height * fMin), true);
                }
                return Build.VERSION.SDK_INT >= 31 ? bitmapCreateScaledBitmap.asShared() : bitmapCreateScaledBitmap;
            default:
                return EnumC11551N.m15819g((EnumC11551N) obj2, (C11557O) obj);
        }
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        ((InterfaceC25705F.c) obj).onPlayerErrorChanged((C25703D) this.f5152b);
    }
}
