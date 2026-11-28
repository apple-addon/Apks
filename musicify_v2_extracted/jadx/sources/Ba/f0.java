package Ba;

import android.view.View;
import androidx.lifecycle.MediatorLiveData;
import com.apple.android.music.collection2.fragment.AlbumPageFragment;
import com.apple.android.music.common.SwipingAddDownloadStateButton;
import com.apple.android.music.common.T0;
import com.apple.android.music.common.U0;
import com.apple.android.music.common.v0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.playback.queue.RadioPlaybackQueueItemProvider;
import com.apple.android.music.viewmodel.FloatingElementsViewModel;
import kotlin.Unit;
import p506z0.C6991o0;
import p506z0.C6993p0;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class f0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1116a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1117b;

    public /* synthetic */ f0(Object obj, int i10) {
        this.f1116a = i10;
        this.f1117b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0070  */
    /* JADX WARN: Code duplicated, block: B:25:0x0074  */
    @Override // p308oi.l
    public final Object invoke(Object obj) {
        MediatorLiveData<T0<MediaEntity>> mediatorLiveData;
        MediaEntity mediaEntity;
        Unit unit;
        switch (this.f1116a) {
            case 0:
                ((FloatingElementsViewModel) this.f1117b).setTopGradientVisible(!((Boolean) obj).booleanValue());
                return Unit.f62964a;
            case 1:
                V0.M graphicsLayer = (V0.M) obj;
                kotlin.jvm.internal.l.g(graphicsLayer, "$this$graphicsLayer");
                Ck.c0 c0Var = (Ck.c0) this.f1117b;
                graphicsLayer.F(Float.intBitsToFloat((int) (c0Var.e() & 4294967295L)));
                graphicsLayer.L1(Float.intBitsToFloat((int) (c0Var.e() >> 32)));
                return Unit.f62964a;
            case 2:
                M0.g gVar = (M0.g) ((p308oi.l) this.f1117b).invoke((M0.l) obj);
                synchronized (M0.n.f11908c) {
                    M0.n.f11909d = M0.n.f11909d.q(gVar.g());
                    Unit unit2 = Unit.f62964a;
                }
                return gVar;
            case 3:
                String key = (String) obj;
                int i10 = AlbumPageFragment.f39671k;
                kotlin.jvm.internal.l.g(key, "key");
                AlbumPageFragment albumPageFragment = (AlbumPageFragment) this.f1117b;
                Relationship viewRelationship = albumPageFragment.y1().getViewRelationship(key);
                if (viewRelationship == null) {
                    return Unit.f62964a;
                }
                View view = albumPageFragment.getView();
                if (view == null) {
                    return Unit.f62964a;
                }
                albumPageFragment.getViewController().B0(viewRelationship, view, key, null);
                return Unit.f62964a;
            case 4:
                MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
                SwipingAddDownloadStateButton swipingAddDownloadStateButton = (SwipingAddDownloadStateButton) this.f1117b;
                if (mediaApiResponse != null) {
                    int i11 = SwipingAddDownloadStateButton.f40662L;
                    MediaEntity[] data = mediaApiResponse.getData();
                    if (data == null || (mediaEntity = (MediaEntity) p042bi.n.S(data)) == null) {
                        mediatorLiveData = swipingAddDownloadStateButton.f40672j;
                        if (mediatorLiveData != null) {
                            mediatorLiveData.postValue(new T0<>(U0.FAIL, null, null));
                        }
                    } else {
                        MediatorLiveData<T0<MediaEntity>> mediatorLiveData2 = swipingAddDownloadStateButton.f40672j;
                        if (mediatorLiveData2 != null) {
                            mediatorLiveData2.postValue(new T0<>(U0.SUCCESS, mediaEntity, null));
                            unit = Unit.f62964a;
                        } else {
                            unit = null;
                        }
                        if (unit == null) {
                            mediatorLiveData = swipingAddDownloadStateButton.f40672j;
                            if (mediatorLiveData != null) {
                                mediatorLiveData.postValue(new T0<>(U0.FAIL, null, null));
                            }
                        }
                    }
                } else {
                    mediatorLiveData = swipingAddDownloadStateButton.f40672j;
                    if (mediatorLiveData != null) {
                        mediatorLiveData.postValue(new T0<>(U0.FAIL, null, null));
                    }
                }
                return Unit.f62964a;
            case 5:
                return ((RadioPlaybackQueueItemProvider) this.f1117b).lambda$listenForEntityChangeNotifications$0((v0) obj);
            case 6:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                ((InterfaceC7000t0) this.f1117b).setValue(bool);
                return Unit.f62964a;
            case 7:
                X0.e record = (X0.e) obj;
                kotlin.jvm.internal.l.g(record, "$this$record");
                ((X0.c) this.f1117b).Z1();
                return Unit.f62964a;
            default:
                return Integer.valueOf(((C6991o0) this.f1117b).f86086a.d(((C6993p0) obj).f86115e));
        }
    }
}
