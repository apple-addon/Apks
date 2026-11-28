package p212K;

import ai.C8537n;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.ActivityC9033t;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.R;
import com.apple.android.music.collection.fragment.DialogHostFragmentKt;
import com.apple.android.music.collection2.fragment.AlbumPageFragment;
import com.apple.android.music.commerce.fragments.C11378b;
import com.apple.android.music.common.C11931r;
import com.apple.android.music.common.actionsheet.C11721s;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.download.EnumC12368g;
import com.apple.android.music.download.controller.C12357a;
import com.apple.android.music.mediaapi.models.Album;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.settings.services.MediaTransferService;
import com.apple.android.music.settings2.fragment.SettingsFragment;
import com.apple.android.music.social.fragments.SocialProfileFragment;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p029B7.InterfaceC0263h;
import p073D7.InterfaceC0798d;
import p089E1.C0953M;
import p095E7.C1010g;
import p095E7.C1012i;
import p095E7.C1023t;
import p095E7.C1024u;
import p095E7.C1025v;
import p095E7.C1026w;
import p095E7.C1027x;
import p095E7.C1028y;
import p118F9.C1369o;
import p262M9.C3671p;
import p293O.EnumC4150D0;
import p347Qb.C4777a;
import p558b0.C9610J1;
import p658gc.C18715d;
import p803oi.InterfaceC21222a;
import p822q0.C21807j;
import p984z0.C25613q;

/* JADX INFO: renamed from: K.l1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3027l1 implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f9852a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f9853b;

    public /* synthetic */ C3027l1(Object obj, int i10) {
        this.f9852a = i10;
        this.f9853b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:49:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:52:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:54:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:63:0x012f  */
    /* JADX WARN: Code duplicated, block: B:65:0x0137  */
    /* JADX WARN: Code duplicated, block: B:68:0x013e  */
    /* JADX WARN: Code duplicated, block: B:70:0x014a  */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        Context context;
        Object obj;
        BaseContentItem baseContentItem;
        Object obj2 = this.f9853b;
        switch (this.f9852a) {
            case 0:
                return Float.valueOf(((C3030m1) obj2).f9857L.f9875e.mo31950p());
            case 1:
                return new C9610J1((EnumC4150D0) obj2);
            case 2:
                int i10 = AlbumPageFragment.f40849k;
                AlbumPageFragment albumPageFragment = (AlbumPageFragment) obj2;
                Album data = albumPageFragment.m15607y1().getData();
                if (data != null && (context = albumPageFragment.getContext()) != null) {
                    InterfaceC0263h state = albumPageFragment.m15607y1().getContainerState().getValue().f942b;
                    C1010g.f3225a.getClass();
                    C19981l.m26525g(state, "state");
                    MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
                    if (mediaLibraryM15114d0 == null || !((C10503a) mediaLibraryM15114d0).isReady()) {
                        obj = C1026w.f3261a;
                    } else if (state.equals(InterfaceC0263h.e.f940a)) {
                        obj = C1023t.f3258a;
                    } else if (state.equals(InterfaceC0263h.c.f938a)) {
                        obj = C1024u.f3259a;
                    } else if (state.equals(InterfaceC0263h.b.f937a)) {
                        obj = C1027x.f3262a;
                    } else if (state.equals(InterfaceC0263h.a.f936a)) {
                        obj = C1028y.f3263a;
                    } else {
                        if (!state.equals(InterfaceC0263h.d.f939a)) {
                            throw new C8537n();
                        }
                        obj = C1025v.f3260a;
                    }
                    data.getId();
                    state.toString();
                    Objects.toString(obj);
                    boolean zM26521c = C19981l.m26521c(obj, C1023t.f3258a);
                    C1012i c1012i = albumPageFragment.f40852c;
                    if (zM26521c) {
                        Context context2 = albumPageFragment.getContext();
                        if (context2 == null) {
                            CollectionItemView collectionItemView = data.toCollectionItemView(null);
                            baseContentItem = collectionItemView instanceof BaseContentItem ? (BaseContentItem) collectionItemView : null;
                            if (baseContentItem != null) {
                                if (albumPageFragment.m15607y1().dispatchContainer(InterfaceC0798d.a.f2683a)) {
                                    EnumC13331b.m16919r(context, baseContentItem);
                                    C1369o.m2304a(baseContentItem, context);
                                }
                            }
                        } else {
                            C18715d.m24829d().getClass();
                            if (C18715d.m24831f(context2)) {
                                CollectionItemView collectionItemView2 = data.toCollectionItemView(null);
                                if (collectionItemView2 instanceof BaseContentItem) {
                                }
                                if (baseContentItem != null) {
                                    if (albumPageFragment.m15607y1().dispatchContainer(InterfaceC0798d.a.f2683a)) {
                                        EnumC13331b.m16919r(context, baseContentItem);
                                        C1369o.m2304a(baseContentItem, context);
                                    }
                                }
                            } else {
                                c1012i.getClass();
                                C18715d.m24829d().getClass();
                                C18715d.m24834i(context2);
                            }
                        }
                    } else if (C19981l.m26521c(obj, C1024u.f3259a)) {
                        Context context3 = albumPageFragment.getContext();
                        if (context3 == null) {
                            CollectionItemView collectionItemView3 = data.toCollectionItemView(null);
                            baseContentItem = collectionItemView3 instanceof BaseContentItem ? (BaseContentItem) collectionItemView3 : null;
                            if (baseContentItem != null) {
                                if (albumPageFragment.m15607y1().dispatchContainer(InterfaceC0798d.b.f2684a)) {
                                    EnumC13331b.m16927z(context, baseContentItem, EnumC13331b.ACTION_CONTEXT_BUTTON);
                                    C12357a.m16308d(context, baseContentItem, false, 20);
                                }
                            }
                        } else {
                            C18715d.m24829d().getClass();
                            if (C18715d.m24831f(context3)) {
                                CollectionItemView collectionItemView4 = data.toCollectionItemView(null);
                                if (collectionItemView4 instanceof BaseContentItem) {
                                }
                                if (baseContentItem != null) {
                                    if (albumPageFragment.m15607y1().dispatchContainer(InterfaceC0798d.b.f2684a)) {
                                        EnumC13331b.m16927z(context, baseContentItem, EnumC13331b.ACTION_CONTEXT_BUTTON);
                                        C12357a.m16308d(context, baseContentItem, false, 20);
                                    }
                                }
                            } else {
                                c1012i.getClass();
                                C18715d.m24829d().getClass();
                                C18715d.m24834i(context3);
                            }
                        }
                    } else if (C19981l.m26521c(obj, C1027x.f3262a)) {
                        Bundle bundle = new Bundle();
                        DialogHostFragmentKt.m15259b(bundle);
                        C3671p.m5699p(C0953M.m1666g(albumPageFragment), R.id.downloading_fragment, bundle, null, null, 12);
                    } else if (C19981l.m26521c(obj, C1028y.f3263a)) {
                        ActivityC9033t activityC9033tRequireActivity = albumPageFragment.requireActivity();
                        BaseActivity baseActivity = activityC9033tRequireActivity instanceof BaseActivity ? (BaseActivity) activityC9033tRequireActivity : null;
                        if (baseActivity != null) {
                            if (MediaTransferService.f50588f == MediaTransferService.EnumC14813b.ONGOING) {
                                String string = MediaTransferService.f50587e == EnumC12368g.SDCARD ? albumPageFragment.getString(R.string.move_offline_assets_to_sdcard_while_removing_alert_message) : albumPageFragment.getString(R.string.move_offline_assets_to_device_while_removing_alert_message);
                                C19981l.m26522d(string);
                                C11378b.c cVar = new C11378b.c();
                                cVar.f41406a = albumPageFragment.getString(R.string.move_offline_assets_while_removing_alert_title);
                                cVar.f41407b = string;
                                baseActivity.mo15647l0(cVar);
                            } else {
                                CollectionItemView collectionItemView5 = data.toCollectionItemView(null);
                                baseContentItem = collectionItemView5 instanceof BaseContentItem ? (BaseContentItem) collectionItemView5 : null;
                                if (baseContentItem != null) {
                                    C11721s.m15944f(baseActivity, baseContentItem, albumPageFragment.m15607y1().getLaunchMode() == 1, false, 48);
                                }
                            }
                        }
                    } else if (C19981l.m26521c(obj, C1026w.f3261a)) {
                        C4777a.f15977a.getClass();
                        if (C4777a.m7054h()) {
                            ActivityC9033t activity = albumPageFragment.getActivity();
                            if (activity != null) {
                                C11931r.m16059u0(activity);
                            }
                        } else {
                            albumPageFragment.showContextualUpsell(data);
                        }
                    } else if (!C19981l.m26521c(obj, C1025v.f3260a)) {
                        throw new C8537n();
                    }
                }
                return Unit.f64582a;
            case 3:
                int i11 = SettingsFragment.f50859Y;
                SettingsFragment settingsFragment = (SettingsFragment) obj2;
                C3671p.m5699p(C0953M.m1666g(settingsFragment), R.id.settings_download_location, null, settingsFragment.f50872d, null, 10);
                return Unit.f64582a;
            case 4:
                int i12 = SocialProfileFragment.f51437g;
                ((SocialProfileFragment) obj2).m19144v1(false);
                return Unit.f64582a;
            case 5:
                return ((C21807j) obj2).m28491b();
            default:
                return ((C25613q) obj2).m31914V();
        }
    }
}
