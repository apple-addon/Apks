package K;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.ActivityC2871t;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.R;
import com.apple.android.music.collection.fragment.DialogHostFragmentKt;
import com.apple.android.music.collection2.fragment.AlbumPageFragment;
import com.apple.android.music.commerce.fragments.C3368b;
import com.apple.android.music.common.actionsheet.C3427s;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.mediaapi.models.Album;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.settings.services.MediaTransferService;
import com.apple.android.music.settings2.fragment.SettingsFragment;
import com.apple.android.music.social.fragments.SocialProfileFragment;
import java.util.Objects;
import kotlin.Unit;
import p024b0.J1;
import p331q0.C5765j;
import p506z0.C6994q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l1 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9740a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f9741b;

    public /* synthetic */ l1(Object obj, int i10) {
        this.f9740a = i10;
        this.f9741b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:49:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:52:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:54:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:63:0x012f  */
    /* JADX WARN: Code duplicated, block: B:65:0x0137  */
    /* JADX WARN: Code duplicated, block: B:68:0x013e  */
    /* JADX WARN: Code duplicated, block: B:70:0x014a  */
    @Override // p308oi.a
    public final Object invoke() {
        Context context;
        Object obj;
        BaseContentItem baseContentItem;
        Object obj2 = this.f9741b;
        switch (this.f9740a) {
            case 0:
                return Float.valueOf(((m1) obj2).f9745L.f9763e.p());
            case 1:
                return new J1((O.D0) obj2);
            case 2:
                int i10 = AlbumPageFragment.f39671k;
                AlbumPageFragment albumPageFragment = (AlbumPageFragment) obj2;
                Album data = albumPageFragment.y1().getData();
                if (data != null && (context = albumPageFragment.getContext()) != null) {
                    B7.h state = albumPageFragment.y1().getContainerState().getValue().f960b;
                    E7.g.f3220a.getClass();
                    kotlin.jvm.internal.l.g(state, "state");
                    MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                    if (mediaLibraryD0 == null || !((com.apple.android.medialibrary.library.a) mediaLibraryD0).isReady()) {
                        obj = E7.w.f3256a;
                    } else if (state.equals(B7.h.e.f958a)) {
                        obj = E7.t.f3253a;
                    } else if (state.equals(B7.h.c.f956a)) {
                        obj = E7.u.f3254a;
                    } else if (state.equals(B7.h.b.f955a)) {
                        obj = E7.x.f3257a;
                    } else if (state.equals(B7.h.a.f954a)) {
                        obj = E7.y.f3258a;
                    } else {
                        if (!state.equals(B7.h.d.f957a)) {
                            throw new p020ai.n();
                        }
                        obj = E7.v.f3255a;
                    }
                    data.getId();
                    state.toString();
                    Objects.toString(obj);
                    boolean zC = kotlin.jvm.internal.l.c(obj, E7.t.f3253a);
                    E7.i iVar = albumPageFragment.f39674c;
                    if (zC) {
                        Context context2 = albumPageFragment.getContext();
                        if (context2 == null) {
                            CollectionItemView collectionItemView = data.toCollectionItemView(null);
                            baseContentItem = collectionItemView instanceof BaseContentItem ? (BaseContentItem) collectionItemView : null;
                            if (baseContentItem != null) {
                                if (albumPageFragment.y1().dispatchContainer(D7.d.a.f2681a)) {
                                    com.apple.android.music.metrics.b.r(context, baseContentItem);
                                    F9.o.a(baseContentItem, context);
                                }
                            }
                        } else {
                            p144gc.d.d().getClass();
                            if (p144gc.d.f(context2)) {
                                CollectionItemView collectionItemView2 = data.toCollectionItemView(null);
                                if (collectionItemView2 instanceof BaseContentItem) {
                                }
                                if (baseContentItem != null) {
                                    if (albumPageFragment.y1().dispatchContainer(D7.d.a.f2681a)) {
                                        com.apple.android.music.metrics.b.r(context, baseContentItem);
                                        F9.o.a(baseContentItem, context);
                                    }
                                }
                            } else {
                                iVar.getClass();
                                p144gc.d.d().getClass();
                                p144gc.d.i(context2);
                            }
                        }
                    } else if (kotlin.jvm.internal.l.c(obj, E7.u.f3254a)) {
                        Context context3 = albumPageFragment.getContext();
                        if (context3 == null) {
                            CollectionItemView collectionItemView3 = data.toCollectionItemView(null);
                            baseContentItem = collectionItemView3 instanceof BaseContentItem ? (BaseContentItem) collectionItemView3 : null;
                            if (baseContentItem != null) {
                                if (albumPageFragment.y1().dispatchContainer(D7.d.b.f2682a)) {
                                    com.apple.android.music.metrics.b.z(context, baseContentItem, com.apple.android.music.metrics.b.ACTION_CONTEXT_BUTTON);
                                    com.apple.android.music.download.controller.a.d(context, baseContentItem, false, 20);
                                }
                            }
                        } else {
                            p144gc.d.d().getClass();
                            if (p144gc.d.f(context3)) {
                                CollectionItemView collectionItemView4 = data.toCollectionItemView(null);
                                if (collectionItemView4 instanceof BaseContentItem) {
                                }
                                if (baseContentItem != null) {
                                    if (albumPageFragment.y1().dispatchContainer(D7.d.b.f2682a)) {
                                        com.apple.android.music.metrics.b.z(context, baseContentItem, com.apple.android.music.metrics.b.ACTION_CONTEXT_BUTTON);
                                        com.apple.android.music.download.controller.a.d(context, baseContentItem, false, 20);
                                    }
                                }
                            } else {
                                iVar.getClass();
                                p144gc.d.d().getClass();
                                p144gc.d.i(context3);
                            }
                        }
                    } else if (kotlin.jvm.internal.l.c(obj, E7.x.f3257a)) {
                        Bundle bundle = new Bundle();
                        DialogHostFragmentKt.b(bundle);
                        M9.p.p(E1.M.g(albumPageFragment), R.id.downloading_fragment, bundle, null, null, 12);
                    } else if (kotlin.jvm.internal.l.c(obj, E7.y.f3258a)) {
                        ActivityC2871t activityC2871tRequireActivity = albumPageFragment.requireActivity();
                        BaseActivity baseActivity = activityC2871tRequireActivity instanceof BaseActivity ? (BaseActivity) activityC2871tRequireActivity : null;
                        if (baseActivity != null) {
                            if (MediaTransferService.f49220f == MediaTransferService.b.ONGOING) {
                                String string = MediaTransferService.f49219e == com.apple.android.music.download.g.SDCARD ? albumPageFragment.getString(R.string.move_offline_assets_to_sdcard_while_removing_alert_message) : albumPageFragment.getString(R.string.move_offline_assets_to_device_while_removing_alert_message);
                                kotlin.jvm.internal.l.d(string);
                                C3368b.c cVar = new C3368b.c();
                                cVar.f40223a = albumPageFragment.getString(R.string.move_offline_assets_while_removing_alert_title);
                                cVar.f40224b = string;
                                baseActivity.l0(cVar);
                            } else {
                                CollectionItemView collectionItemView5 = data.toCollectionItemView(null);
                                baseContentItem = collectionItemView5 instanceof BaseContentItem ? (BaseContentItem) collectionItemView5 : null;
                                if (baseContentItem != null) {
                                    C3427s.f(baseActivity, baseContentItem, albumPageFragment.y1().getLaunchMode() == 1, false, 48);
                                }
                            }
                        }
                    } else if (kotlin.jvm.internal.l.c(obj, E7.w.f3256a)) {
                        Qb.a.f15781a.getClass();
                        if (Qb.a.h()) {
                            ActivityC2871t activity = albumPageFragment.getActivity();
                            if (activity != null) {
                                com.apple.android.music.common.r.u0(activity);
                            }
                        } else {
                            albumPageFragment.showContextualUpsell(data);
                        }
                    } else if (!kotlin.jvm.internal.l.c(obj, E7.v.f3255a)) {
                        throw new p020ai.n();
                    }
                }
                return Unit.f62964a;
            case 3:
                int i11 = SettingsFragment.f49489Y;
                SettingsFragment settingsFragment = (SettingsFragment) obj2;
                M9.p.p(E1.M.g(settingsFragment), R.id.settings_download_location, null, settingsFragment.f49502d, null, 10);
                return Unit.f62964a;
            case 4:
                int i12 = SocialProfileFragment.f50066g;
                ((SocialProfileFragment) obj2).v1(false);
                return Unit.f62964a;
            case 5:
                return ((C5765j) obj2).b();
            default:
                return ((C6994q) obj2).V();
        }
    }
}
