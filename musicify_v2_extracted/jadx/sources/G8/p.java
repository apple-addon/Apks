package G8;

import C3.C1004w;
import J4.B;
import J4.r4;
import J4.z4;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.apple.android.music.common.N;
import com.apple.android.music.common.O;
import com.apple.android.music.common.activity.PlayerActivity;
import com.apple.android.music.connect.activity.ConnectPostDetailPageActivity;
import com.apple.android.music.library.LibraryBaseViewModel;
import com.apple.android.music.library.fragments.LibraryDetailsPageFragment;
import com.apple.android.music.model.BaseCollectionItemView;
import com.apple.android.music.model.ConnectPostResponse;
import com.apple.android.music.playback.MediaSessionConstants;
import p509z3.D;
import p509z3.F;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class p implements Dh.e, C1004w.a, Tf.e, Dh.g, ug.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5113a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5114b;

    public /* synthetic */ p(Object obj, int i10) {
        this.f5113a = i10;
        this.f5114b = obj;
    }

    @Override // ug.b
    public void a(ug.a aVar) {
        p366rg.a aVar2 = (p366rg.a) this.f5114b;
        synchronized (aVar2) {
            try {
                if (aVar2.f75136b instanceof ug.c) {
                    aVar2.f75137c.add(aVar);
                }
                aVar2.f75136b.a(aVar);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // Dh.e
    public void accept(Object obj) throws Throwable {
        Object obj2 = this.f5114b;
        switch (this.f5113a) {
            case 0:
                Throwable it = (Throwable) obj;
                kotlin.jvm.internal.l.g(it, "it");
                ((x) obj2).k("handleContainerItemDownloadComplete query operation resulted in ERROR");
                break;
            case 1:
            case 2:
            case 3:
            default:
                com.apple.android.medialibrary.results.l lVar = (com.apple.android.medialibrary.results.l) obj;
                ((int[]) obj2)[0] = lVar.getItemCount();
                lVar.release();
                break;
            case 4:
                PlayerActivity.m mVar = PlayerActivity.f41235p1;
                Bundle bundle = new Bundle();
                bundle.putBoolean(MediaSessionConstants.COMMAND_ARGUMENT_OVERWRITE_CAST_REMOTE_QUEUE, ((Boolean) obj).booleanValue());
                ((B) obj2).q0(new r4(MediaSessionConstants.COMMAND_OVERWRITE_CAST_REMOTE_QUEUE, bundle), bundle);
                break;
            case 5:
                ConnectPostResponse connectPostResponse = (ConnectPostResponse) obj;
                int i10 = ConnectPostDetailPageActivity.f42904W0;
                ConnectPostDetailPageActivity connectPostDetailPageActivity = (ConnectPostDetailPageActivity) obj2;
                connectPostDetailPageActivity.getClass();
                if (connectPostResponse != null && connectPostResponse.getPost() != null && connectPostResponse.getStorePlatformData() != null) {
                    connectPostDetailPageActivity.f42906T0 = connectPostResponse.getPost();
                    BaseCollectionItemView baseCollectionItemView = (BaseCollectionItemView) connectPostResponse.getStorePlatformData().get(connectPostDetailPageActivity.f42906T0.targetId);
                    if (baseCollectionItemView != null) {
                        connectPostDetailPageActivity.f42906T0.setPostItem(baseCollectionItemView);
                        connectPostDetailPageActivity.f42905S0 = baseCollectionItemView.getUrl();
                    }
                    connectPostDetailPageActivity.Y0(connectPostDetailPageActivity.f42906T0);
                    break;
                }
                break;
            case 6:
                ((LibraryBaseViewModel) obj2).lambda$reinitializeLibrary$8((Throwable) obj);
                break;
            case 7:
                SwipeRefreshLayout swipeRefreshLayout = ((LibraryDetailsPageFragment.a) obj2).f43828a.f43803X;
                if (swipeRefreshLayout != null) {
                    swipeRefreshLayout.setRefreshing(false);
                }
                break;
        }
    }

    @Override // Tf.e
    public Object apply(Object obj) {
        int i10 = this.f5113a;
        Object obj2 = this.f5114b;
        switch (i10) {
            case 2:
                z4 z4Var = (z4) obj2;
                Bitmap bitmapCreateScaledBitmap = (Bitmap) obj;
                z4Var.getClass();
                int width = bitmapCreateScaledBitmap.getWidth();
                int i11 = z4Var.f9157b;
                if (width > i11 || bitmapCreateScaledBitmap.getHeight() > i11) {
                    float f10 = i11;
                    float width2 = bitmapCreateScaledBitmap.getWidth();
                    float height = bitmapCreateScaledBitmap.getHeight();
                    float fMin = Math.min(f10 / width2, f10 / height);
                    bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapCreateScaledBitmap, (int) (width2 * fMin), (int) (height * fMin), true);
                }
                return Build.VERSION.SDK_INT >= 31 ? bitmapCreateScaledBitmap.asShared() : bitmapCreateScaledBitmap;
            default:
                return N.g((N) obj2, (O) obj);
        }
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        ((F.c) obj).onPlayerErrorChanged((D) this.f5114b);
    }
}
