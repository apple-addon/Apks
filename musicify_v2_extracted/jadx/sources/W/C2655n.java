package W;

import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.room.C2968b;
import com.apple.android.music.collection.fragment.DialogHostFragment;
import com.apple.android.music.collection.mediaapi.fragment.ManageCollabEpoxyController;
import com.apple.android.music.collection.mediaapi.fragment.ManageCollaboratorsFragment;
import com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.playback.controller.MediaPlayerController;
import com.apple.android.music.ui.modal.C4134y0;
import java.util.ArrayList;
import kotlin.Unit;
import p024b0.R0;
import p033b9.C3087a;
import p311p0.InterfaceC5634q;
import p338q8.AbstractC6074q4;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: W.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2655n implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24550a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f24551b;

    public /* synthetic */ C2655n(Object obj, int i10) {
        this.f24550a = i10;
        this.f24551b = obj;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        int i10 = 4;
        int i11 = 0;
        Object obj2 = this.f24551b;
        switch (this.f24550a) {
            case 0:
                ((m1.y0.a) obj).h((p252m1.y0) obj2, 0, 0, 0.0f);
                return Unit.f62964a;
            case 1:
                R0 KeyboardActions = (R0) obj;
                kotlin.jvm.internal.l.g(KeyboardActions, "$this$KeyboardActions");
                ((p308oi.a) obj2).invoke();
                return Unit.f62964a;
            case 2:
                MediaPlayerController.Listener listener = (MediaPlayerController.Listener) obj;
                kotlin.jvm.internal.l.g(listener, "listener");
                Y9.f fVar = (Y9.f) obj2;
                listener.onPlaybackShuffleModeChanged(fVar, fVar.getShuffleMode());
                return Unit.f62964a;
            case 3:
                p295o5.c it = (p295o5.c) obj;
                kotlin.jvm.internal.l.g(it, "it");
                ((Ck.i0) obj2).invoke(new C2968b(it));
                return Unit.f62964a;
            case 4:
                String str = DialogHostFragment.f38410d;
                ((AbstractC6074q4) obj2).r0((Drawable) obj);
                return Unit.f62964a;
            case 5:
                p359r9.c cVar = (p359r9.c) obj;
                ManageCollaboratorsFragment manageCollaboratorsFragment = (ManageCollaboratorsFragment) obj2;
                ManageCollabEpoxyController manageCollabEpoxyController = manageCollaboratorsFragment.f38789a;
                if (manageCollabEpoxyController != null) {
                    manageCollabEpoxyController.setData(manageCollaboratorsFragment.d1().getPlaylistCollectionItemView(), cVar);
                }
                return Unit.f62964a;
            case 6:
                return AlbumViewModel.loadAlbumBySong$lambda$2((AlbumViewModel) obj2, (MediaApiResponse) obj);
            case 7:
                String[] strArr = (String[]) obj;
                String str2 = strArr != null ? (String) p042bi.n.S(strArr) : null;
                if (str2 != null && str2.length() > 0) {
                    ((InterfaceC7000t0) obj2).setValue(str2);
                    P9.f.a(new P9.e(com.apple.android.music.viewmodel.g.LIBRARY_PINS_FORCE_NEW_QUERY, 0));
                }
                return Unit.f62964a;
            case 8:
                View view = (View) obj;
                kotlin.jvm.internal.l.g(view, "<this>");
                ((Y7.d) obj2).f(view.getWidth(), view.getHeight());
                return Unit.f62964a;
            case 9:
                U.E LazyColumnBottomSheet = (U.E) obj;
                kotlin.jvm.internal.l.g(LazyColumnBottomSheet, "$this$LazyColumnBottomSheet");
                C4134y0 c4134y0 = (C4134y0) obj2;
                if (c4134y0 != null) {
                    ArrayList arrayList = c4134y0.f51052a;
                    for (Object obj3 : arrayList) {
                        int i12 = i11 + 1;
                        if (i11 < 0) {
                            p042bi.o.z();
                            throw null;
                        }
                        com.apple.android.music.ui.modal.K k10 = (com.apple.android.music.ui.modal.K) obj3;
                        if (!k10.f50706a.isEmpty()) {
                            if (k10.f50707b) {
                                U.E.f(LazyColumnBottomSheet, "library_pin_actions", new H0.h(1984571230, new com.apple.android.music.ui.modal.F(k10), true), 2);
                            } else {
                                ArrayList arrayList2 = k10.f50706a;
                                U.E.d(LazyColumnBottomSheet, arrayList2.size(), new C3087a(arrayList2, i10), new H0.h(250578892, new com.apple.android.music.ui.modal.G(arrayList2), true), 4);
                            }
                            if (p042bi.o.s(arrayList) != i11) {
                                U.E.f(LazyColumnBottomSheet, null, com.apple.android.music.ui.modal.N.f50740a, 3);
                            }
                        }
                        i11 = i12;
                    }
                }
                return Unit.f62964a;
            case 10:
                X0.c drawWithContent = (X0.c) obj;
                kotlin.jvm.internal.l.g(drawWithContent, "$this$drawWithContent");
                Y0.e eVar = (Y0.e) obj2;
                drawWithContent.h1(O1.m.b(drawWithContent.c()), eVar, new Ba.f0(drawWithContent, 7));
                Y0.g.a(drawWithContent, eVar);
                return Unit.f62964a;
            case 11:
                return new p172i0.f((p172i0.c) obj2);
            case 12:
                p173i1.x xVar = (p173i1.x) obj;
                if (((InterfaceC5634q) obj2).b(xVar.f59533c)) {
                    xVar.a();
                }
                return Unit.f62964a;
            case 13:
                p447w1.L l = (p447w1.L) obj;
                p447w1.H.l((String) obj2, l);
                p447w1.K<Float> k11 = p447w1.D.f80084t;
                p445vi.l<Object> lVar = p447w1.H.f80111a[11];
                l.d(k11, Float.valueOf(0.0f));
                return Unit.f62964a;
            default:
                ((p308oi.l) obj2).invoke(Float.valueOf((int) (((O1.l) obj).f14406a & 4294967295L)));
                return Unit.f62964a;
        }
    }
}
