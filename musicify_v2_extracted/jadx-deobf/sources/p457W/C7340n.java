package p457W;

import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.room.C9483b;
import bi.C10075n;
import bi.C10076o;
import com.apple.android.music.collection.fragment.DialogHostFragment;
import com.apple.android.music.collection.mediaapi.fragment.ManageCollabEpoxyController;
import com.apple.android.music.collection.mediaapi.fragment.ManageCollaboratorsFragment;
import com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.p586ui.modal.C15371F;
import com.apple.android.music.p586ui.modal.C15373G;
import com.apple.android.music.p586ui.modal.C15381K;
import com.apple.android.music.p586ui.modal.C15387N;
import com.apple.android.music.p586ui.modal.C15477y0;
import com.apple.android.music.playback.controller.MediaPlayerController;
import com.apple.android.music.viewmodel.EnumC15620g;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p032Ba.C0314f0;
import p064Ck.C0695i0;
import p151H0.C1852h;
import p295O1.C4298l;
import p295O1.C4299m;
import p324P9.C4593e;
import p324P9.C4594f;
import p418U.InterfaceC6502E;
import p478X0.InterfaceC7566c;
import p498Y0.C7880e;
import p498Y0.C7882g;
import p505Y7.TextureViewSurfaceTextureListenerC7945d;
import p507Y9.C7955f;
import p558b0.InterfaceC9632R0;
import p567b9.C9874a;
import p682i0.C19031c;
import p682i0.C19034f;
import p683i1.C19081x;
import p757m1.AbstractC20556y0;
import p790o5.InterfaceC21052c;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p807p0.InterfaceC21354q;
import p829q8.AbstractC22598q4;
import p850r9.C22933c;
import p921w1.C24245D;
import p921w1.C24249H;
import p921w1.C24252K;
import p921w1.InterfaceC24253L;
import p984z0.InterfaceC25623t0;
import vi.InterfaceC23823l;

/* JADX INFO: renamed from: W.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C7340n implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f24871a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f24872b;

    public /* synthetic */ C7340n(Object obj, int i10) {
        this.f24871a = i10;
        this.f24872b = obj;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        int i10 = 4;
        int i11 = 0;
        Object obj2 = this.f24872b;
        switch (this.f24871a) {
            case 0:
                ((AbstractC20556y0.a) obj).m27094h((AbstractC20556y0) obj2, 0, 0, 0.0f);
                return Unit.f64582a;
            case 1:
                InterfaceC9632R0 KeyboardActions = (InterfaceC9632R0) obj;
                C19981l.m26525g(KeyboardActions, "$this$KeyboardActions");
                ((InterfaceC21222a) obj2).invoke();
                return Unit.f64582a;
            case 2:
                MediaPlayerController.Listener listener = (MediaPlayerController.Listener) obj;
                C19981l.m26525g(listener, "listener");
                C7955f c7955f = (C7955f) obj2;
                listener.onPlaybackShuffleModeChanged(c7955f, c7955f.getShuffleMode());
                return Unit.f64582a;
            case 3:
                InterfaceC21052c it = (InterfaceC21052c) obj;
                C19981l.m26525g(it, "it");
                ((C0695i0) obj2).invoke(new C9483b(it));
                return Unit.f64582a;
            case 4:
                String str = DialogHostFragment.f39579d;
                ((AbstractC22598q4) obj2).mo29025r0((Drawable) obj);
                return Unit.f64582a;
            case 5:
                C22933c c22933c = (C22933c) obj;
                ManageCollaboratorsFragment manageCollaboratorsFragment = (ManageCollaboratorsFragment) obj2;
                ManageCollabEpoxyController manageCollabEpoxyController = manageCollaboratorsFragment.f39960a;
                if (manageCollabEpoxyController != null) {
                    manageCollabEpoxyController.setData(manageCollaboratorsFragment.m15497d1().getPlaylistCollectionItemView(), c22933c);
                }
                return Unit.f64582a;
            case 6:
                return AlbumViewModel.loadAlbumBySong$lambda$2((AlbumViewModel) obj2, (MediaApiResponse) obj);
            case 7:
                String[] strArr = (String[]) obj;
                String str2 = strArr != null ? (String) C10075n.m14359S(strArr) : null;
                if (str2 != null && str2.length() > 0) {
                    ((InterfaceC25623t0) obj2).setValue(str2);
                    C4594f.m6896a(new C4593e(EnumC15620g.LIBRARY_PINS_FORCE_NEW_QUERY, 0));
                }
                return Unit.f64582a;
            case 8:
                View view = (View) obj;
                C19981l.m26525g(view, "<this>");
                ((TextureViewSurfaceTextureListenerC7945d) obj2).m10407f(view.getWidth(), view.getHeight());
                return Unit.f64582a;
            case 9:
                InterfaceC6502E LazyColumnBottomSheet = (InterfaceC6502E) obj;
                C19981l.m26525g(LazyColumnBottomSheet, "$this$LazyColumnBottomSheet");
                C15477y0 c15477y0 = (C15477y0) obj2;
                if (c15477y0 != null) {
                    ArrayList arrayList = c15477y0.f52430a;
                    for (Object obj3 : arrayList) {
                        int i12 = i11 + 1;
                        if (i11 < 0) {
                            C10076o.m14396z();
                            throw null;
                        }
                        C15381K c15381k = (C15381K) obj3;
                        if (!c15381k.f52080a.isEmpty()) {
                            if (c15381k.f52081b) {
                                InterfaceC6502E.m8744f(LazyColumnBottomSheet, "library_pin_actions", new C1852h(1984571230, new C15371F(c15381k), true), 2);
                            } else {
                                ArrayList arrayList2 = c15381k.f52080a;
                                InterfaceC6502E.m8743d(LazyColumnBottomSheet, arrayList2.size(), new C9874a(arrayList2, i10), new C1852h(250578892, new C15373G(arrayList2), true), 4);
                            }
                            if (C10076o.m14389s(arrayList) != i11) {
                                InterfaceC6502E.m8744f(LazyColumnBottomSheet, null, C15387N.f52115a, 3);
                            }
                        }
                        i11 = i12;
                    }
                }
                return Unit.f64582a;
            case 10:
                InterfaceC7566c drawWithContent = (InterfaceC7566c) obj;
                C19981l.m26525g(drawWithContent, "$this$drawWithContent");
                C7880e c7880e = (C7880e) obj2;
                drawWithContent.mo10051h1(C4299m.m6494b(drawWithContent.mo10050c()), c7880e, new C0314f0(drawWithContent, 7));
                C7882g.m10332a(drawWithContent, c7880e);
                return Unit.f64582a;
            case 11:
                return new C19034f((C19031c) obj2);
            case 12:
                C19081x c19081x = (C19081x) obj;
                if (((InterfaceC21354q) obj2).mo26986b(c19081x.f61095c)) {
                    c19081x.m25297a();
                }
                return Unit.f64582a;
            case 13:
                InterfaceC24253L interfaceC24253L = (InterfaceC24253L) obj;
                C24249H.m30472l((String) obj2, interfaceC24253L);
                C24252K<Float> c24252k = C24245D.f81908t;
                InterfaceC23823l<Object> interfaceC23823l = C24249H.f81936a[11];
                interfaceC24253L.mo11527d(c24252k, Float.valueOf(0.0f));
                return Unit.f64582a;
            default:
                ((InterfaceC21233l) obj2).invoke(Float.valueOf((int) (((C4298l) obj).f14589a & 4294967295L)));
                return Unit.f64582a;
        }
    }
}
