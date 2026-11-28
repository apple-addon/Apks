package p032Ba;

import android.view.View;
import androidx.lifecycle.MediatorLiveData;
import bi.C10075n;
import com.apple.android.music.collection2.fragment.AlbumPageFragment;
import com.apple.android.music.common.C11590T0;
import com.apple.android.music.common.C11954v0;
import com.apple.android.music.common.EnumC11592U0;
import com.apple.android.music.common.SwipingAddDownloadStateButton;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.playback.queue.RadioPlaybackQueueItemProvider;
import com.apple.android.music.viewmodel.FloatingElementsViewModel;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p064Ck.C0683c0;
import p253M0.AbstractC3574g;
import p253M0.C3579l;
import p253M0.C3581n;
import p438V0.InterfaceC6967M;
import p478X0.InterfaceC7566c;
import p478X0.InterfaceC7568e;
import p803oi.InterfaceC21233l;
import p984z0.C25608o0;
import p984z0.C25611p0;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: Ba.f0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C0314f0 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1098a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f1099b;

    public /* synthetic */ C0314f0(Object obj, int i10) {
        this.f1098a = i10;
        this.f1099b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0070  */
    /* JADX WARN: Code duplicated, block: B:25:0x0074  */
    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        MediatorLiveData<C11590T0<MediaEntity>> mediatorLiveData;
        MediaEntity mediaEntity;
        Unit unit;
        switch (this.f1098a) {
            case 0:
                ((FloatingElementsViewModel) this.f1099b).setTopGradientVisible(!((Boolean) obj).booleanValue());
                return Unit.f64582a;
            case 1:
                InterfaceC6967M graphicsLayer = (InterfaceC6967M) obj;
                C19981l.m26525g(graphicsLayer, "$this$graphicsLayer");
                C0683c0 c0683c0 = (C0683c0) this.f1099b;
                graphicsLayer.mo9340F(Float.intBitsToFloat((int) (c0683c0.m1257e() & 4294967295L)));
                graphicsLayer.mo9344L1(Float.intBitsToFloat((int) (c0683c0.m1257e() >> 32)));
                return Unit.f64582a;
            case 2:
                AbstractC3574g abstractC3574g = (AbstractC3574g) ((InterfaceC21233l) this.f1099b).invoke((C3579l) obj);
                synchronized (C3581n.f12048c) {
                    C3581n.f12049d = C3581n.f12049d.m5527q(abstractC3574g.mo5487g());
                    Unit unit2 = Unit.f64582a;
                }
                return abstractC3574g;
            case 3:
                String key = (String) obj;
                int i10 = AlbumPageFragment.f40849k;
                C19981l.m26525g(key, "key");
                AlbumPageFragment albumPageFragment = (AlbumPageFragment) this.f1099b;
                Relationship viewRelationship = albumPageFragment.m15607y1().getViewRelationship(key);
                if (viewRelationship == null) {
                    return Unit.f64582a;
                }
                View view = albumPageFragment.getView();
                if (view == null) {
                    return Unit.f64582a;
                }
                albumPageFragment.getViewController().m16103B0(viewRelationship, view, key, null);
                return Unit.f64582a;
            case 4:
                MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
                SwipingAddDownloadStateButton swipingAddDownloadStateButton = (SwipingAddDownloadStateButton) this.f1099b;
                if (mediaApiResponse != null) {
                    int i11 = SwipingAddDownloadStateButton.f41849L;
                    MediaEntity[] data = mediaApiResponse.getData();
                    if (data == null || (mediaEntity = (MediaEntity) C10075n.m14359S(data)) == null) {
                        mediatorLiveData = swipingAddDownloadStateButton.f41859j;
                        if (mediatorLiveData != null) {
                            mediatorLiveData.postValue(new C11590T0<>(EnumC11592U0.FAIL, null, null));
                        }
                    } else {
                        MediatorLiveData<C11590T0<MediaEntity>> mediatorLiveData2 = swipingAddDownloadStateButton.f41859j;
                        if (mediatorLiveData2 != null) {
                            mediatorLiveData2.postValue(new C11590T0<>(EnumC11592U0.SUCCESS, mediaEntity, null));
                            unit = Unit.f64582a;
                        } else {
                            unit = null;
                        }
                        if (unit == null) {
                            mediatorLiveData = swipingAddDownloadStateButton.f41859j;
                            if (mediatorLiveData != null) {
                                mediatorLiveData.postValue(new C11590T0<>(EnumC11592U0.FAIL, null, null));
                            }
                        }
                    }
                } else {
                    mediatorLiveData = swipingAddDownloadStateButton.f41859j;
                    if (mediatorLiveData != null) {
                        mediatorLiveData.postValue(new C11590T0<>(EnumC11592U0.FAIL, null, null));
                    }
                }
                return Unit.f64582a;
            case 5:
                return ((RadioPlaybackQueueItemProvider) this.f1099b).lambda$listenForEntityChangeNotifications$0((C11954v0) obj);
            case 6:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                ((InterfaceC25623t0) this.f1099b).setValue(bool);
                return Unit.f64582a;
            case 7:
                InterfaceC7568e record = (InterfaceC7568e) obj;
                C19981l.m26525g(record, "$this$record");
                ((InterfaceC7566c) this.f1099b).mo10035Z1();
                return Unit.f64582a;
            default:
                return Integer.valueOf(((C25608o0) this.f1099b).f87997a.m31787d(((C25611p0) obj).f88028e));
        }
    }
}
