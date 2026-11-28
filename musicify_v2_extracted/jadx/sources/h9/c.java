package h9;

import C9.C1012e;
import F9.o;
import G8.p;
import J3.C1330c;
import J3.C1363u;
import M9.s;
import android.content.Context;
import android.os.Bundle;
import android.util.Pair;
import android.view.View;
import android.widget.CompoundButton;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.l;
import com.apple.android.music.R;
import com.apple.android.music.common.D0;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.common.r;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.library.fragments.LibraryDetailsPageFragment;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.model.BaseShow;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.BR;
import com.apple.android.music.player.L0;
import com.apple.android.music.storeapi.model.UserProfile;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import p120f9.f;
import p202ja.Y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class c extends r {

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public boolean f59087T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public long f59088U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public int f59089V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public boolean f59090W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public BitSet f59091X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public boolean f59092Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public boolean f59093Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f59094a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public LibrarySections f59095b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f59096c0;

    public c(Context context, p120f9.b bVar, J9.a aVar, LibraryDetailsPageFragment libraryDetailsPageFragment) {
        super(context, null);
        this.f59089V = 1;
        this.f59091X = new BitSet(2);
        if (aVar != null) {
            this.f41695b = aVar;
        }
        A0(bVar);
    }

    public final void A0(p120f9.b bVar) {
        this.f41694a = bVar;
        if (bVar == null) {
            return;
        }
        boolean z10 = bVar instanceof f;
        if (bVar.f58030k != null) {
            this.f59094a0 = true;
        }
    }

    public final boolean B0() {
        LibrarySections librarySections;
        return this.f59096c0 && (librarySections = this.f59095b0) != null && Y.e(librarySections);
    }

    @Override // com.apple.android.music.common.r
    public final s.a G(BaseActivity baseActivity, int i10, CollectionItemView collectionItemView, String str, View view) {
        if (this.f59089V == 7 && collectionItemView != null && (o.u(collectionItemView.getContentType()) || o.q(collectionItemView.getContentType()))) {
            this.f41704x = x0();
        }
        s.a aVarG = super.G(baseActivity, i10, collectionItemView, str, view);
        String title = collectionItemView.getTitle();
        Bundle bundle = aVarG.f12367a;
        bundle.putString("intent_key_library_detail_title", title);
        if (this.f59087T) {
            bundle.putBoolean("intent_key_show_albums", true);
        }
        return aVarG;
    }

    @Override // com.apple.android.music.common.r
    public final boolean S() {
        return this.f59093Z;
    }

    @Override // com.apple.android.music.common.r, com.apple.android.music.common.R0
    public final void e(CompoundButton compoundButton, boolean z10, CollectionItemView collectionItemView, int i10) {
        if (this.f41695b != null) {
            if (this.f59091X == null) {
                this.f59091X = new BitSet(2);
            }
            if (z10) {
                if (!this.f59091X.get(i10)) {
                    this.f59091X.set(i10);
                    List list = Collections.EMPTY_LIST;
                    if (collectionItemView != null && collectionItemView.getContentType() != 35) {
                        collectionItemView.getTitle();
                        this.f41695b.E(C1012e.i(collectionItemView), null, -1);
                    }
                }
            } else if (this.f59091X.get(i10)) {
                this.f59091X.clear(i10);
                List list2 = Collections.EMPTY_LIST;
                if (collectionItemView != null && collectionItemView.getContentType() != 35) {
                    collectionItemView.getTitle();
                    this.f41695b.n(C1012e.i(collectionItemView), null);
                }
            } else {
                List list3 = Collections.EMPTY_LIST;
                if (collectionItemView != null && collectionItemView.getContentType() != 35) {
                    collectionItemView.getTitle();
                    this.f41695b.n(C1012e.i(collectionItemView), null);
                }
            }
            Objects.toString(this.f59091X);
        }
    }

    @Override // com.apple.android.music.common.r, com.apple.android.music.common.R0
    public final void h(View view) {
        List<MediaEntity> list;
        List<MediaEntity> list2;
        if (view.getId() == R.id.button_play) {
            Z6.f fVar = this.f41694a;
            if ((fVar instanceof p120f9.b) && (list2 = ((p120f9.b) fVar).f58025e) != null && list2.size() > 0) {
                z0(false);
                return;
            }
            Z6.f fVar2 = this.f41694a;
            if ((fVar2 instanceof p120f9.b ? ((p120f9.b) fVar2).f58029j : 0) > 0) {
                boolean zB0 = B0();
                F9.a.b bVar = new F9.a.b();
                bVar.f4114e = true;
                int i10 = this.f59089V;
                long j10 = this.f59088U;
                bVar.f4111b = i10;
                bVar.f4113d = j10;
                bVar.f4110a = this.f59090W;
                bVar.f4116g = zB0;
                bVar.f4112c = y0();
                L0.z(new F9.a(bVar), K(), null);
                return;
            }
            return;
        }
        if (view.getId() != R.id.button_shuffle) {
            super.h(view);
            return;
        }
        Z6.f fVar3 = this.f41694a;
        if ((fVar3 instanceof p120f9.b) && (list = ((p120f9.b) fVar3).f58025e) != null && list.size() > 0) {
            z0(true);
            return;
        }
        Z6.f fVar4 = this.f41694a;
        if ((fVar4 instanceof p120f9.b ? ((p120f9.b) fVar4).f58029j : 0) > 0) {
            boolean zB1 = B0();
            F9.a.b bVar2 = new F9.a.b();
            bVar2.f4114e = true;
            int i11 = this.f59089V;
            long j11 = this.f59088U;
            bVar2.f4111b = i11;
            bVar2.f4113d = j11;
            bVar2.f4110a = this.f59090W;
            bVar2.f4116g = zB1;
            bVar2.f4112c = y0();
            L0.L(new F9.a(bVar2), K(), null);
        }
    }

    @Override // com.apple.android.music.common.r, p239l7.b
    public final boolean m(int i10) {
        Objects.toString(this.f59091X);
        boolean zM = super.m(i10);
        BitSet bitSet = this.f59091X;
        if (bitSet != null && bitSet.get(i10) && !zM) {
            this.f59091X.clear(i10);
        }
        return zM;
    }

    @Override // com.apple.android.music.common.r
    public final boolean m0(BaseActivity baseActivity, CollectionItemView collectionItemView) {
        return true;
    }

    @Override // com.apple.android.music.common.r, com.apple.android.music.common.R0
    public final boolean s(int i10, View view, CollectionItemView collectionItemView) {
        if (collectionItemView != null && (o.u(collectionItemView.getContentType()) || o.q(collectionItemView.getContentType()))) {
            this.f41704x = x0();
        }
        if (this.f41697d == null) {
            return super.s(i10, view, collectionItemView);
        }
        return true;
    }

    public final void w0(int i10, View view, CollectionItemView collectionItemView) {
        M6.d dVarC;
        if (collectionItemView.isFolder()) {
            this.f41697d = this.f41697d;
            this.f41705y++;
            a0(collectionItemView, view, i10, null);
            return;
        }
        M6.d dVar = new M6.d(MediaLibrary.e.EntityTypeContainer, M6.d.b.ID_TYPE_PID, collectionItemView.getPersistentId());
        dVar.f12307a.get().setFromCollectionLibrary(this.f41701h);
        N6.f.a aVar = new N6.f.a();
        int[] iArr = new int[1];
        aVar.f13181f = this.f41701h;
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 != null) {
            ((com.apple.android.medialibrary.library.a) mediaLibraryD0).e(dVar, new N6.f(aVar)).j(new p(iArr, 8), new D0().a());
            CollectionItemView collectionItemView2 = this.f41697d;
            Objects.toString(this.f41704x);
            dVar.f12307a.get().setFromCollectionLibrary(this.f41701h);
            F9.a aVar2 = this.f41704x;
            if (aVar2 != null && (dVarC = o.c(aVar2)) != null) {
                dVar.e(Collections.singletonList(dVarC));
            }
            K();
            UserProfile userProfileC = Xa.c.c();
            ((com.apple.android.medialibrary.library.a) com.apple.android.medialibrary.library.a.d0()).T(dVar, collectionItemView2, userProfileC != null ? userProfileC.getSocialProfileId() : "", true).f(new b(this, dVar)).j(new C1363u(iArr, collectionItemView), new D0().a());
        }
        int i11 = this.f41705y + 1;
        for (int i12 = 1; i12 < i11; i12++) {
            Hj.d.b(view).f();
        }
    }

    public final F9.a x0() {
        F9.a.b bVar = new F9.a.b();
        bVar.f4114e = true;
        int i10 = this.f59089V;
        long j10 = this.f59088U;
        bVar.f4111b = i10;
        bVar.f4113d = j10;
        bVar.f4110a = this.f59090W;
        bVar.f4112c = y0();
        return new F9.a(bVar);
    }

    public final int y0() {
        if (this.f41694a == null) {
            return 1;
        }
        for (int i10 = 0; i10 < this.f41694a.getItemCount(); i10++) {
            CollectionItemView itemAtIndex = this.f41694a.getItemAtIndex(i10);
            if (itemAtIndex != null) {
                int contentType = itemAtIndex.getContentType();
                if (contentType == 2) {
                    return 2;
                }
                if (o.u(contentType) || o.q(contentType)) {
                    return 1;
                }
            }
        }
        return 1;
    }

    @Override // com.apple.android.music.common.r, com.apple.android.music.common.R0
    public final void z(int i10, View view, CollectionItemView collectionItemView) {
        l lVar;
        int iC;
        String targetName;
        ClickEvent.ClickTargetType clickTargetType;
        int iKeyAt;
        p120f9.b bVar;
        List<MediaEntity> list;
        l lVar2;
        CollectionItemView collectionItemView2 = collectionItemView;
        if (this.f59094a0) {
            if (i10 == 1) {
                K();
                w0(i10, view, collectionItemView);
                return;
            }
            i10 -= 3;
        }
        int i11 = i10;
        if (this.f59087T && collectionItemView2.getContentType() == 39) {
            if (this.f59092Y) {
                Bundle bundleB = F9.f.b(R.id.shows_fragment, "intent_destination_id");
                bundleB.putString("adamId", collectionItemView2.getId());
                bundleB.putLong("medialibrary_pid", collectionItemView2.getPersistentId());
                bundleB.putString("titleOfPage", collectionItemView2.getSubTitle());
                bundleB.putString("url", collectionItemView2.getUrl());
                M9.p.o(view, bundleB.getInt("intent_destination_id", R.id.destination_none), bundleB);
                return;
            }
            Bundle bundleB2 = F9.f.b(R.id.artist_fragment, "intent_destination_id");
            bundleB2.putString("adamId", collectionItemView2.getId());
            bundleB2.putLong("medialibrary_pid", collectionItemView2.getPersistentId());
            bundleB2.putString("titleOfPage", collectionItemView2.getSubTitle());
            bundleB2.putInt("intent_key_content_type", 6);
            M9.p.o(view, bundleB2.getInt("intent_destination_id", R.id.destination_none), bundleB2);
            return;
        }
        int iC2 = -1;
        if ((collectionItemView2.getContentType() == 1 || collectionItemView2.getContentType() == 36) && this.f41695b == null) {
            boolean zB0 = B0();
            int contentType = collectionItemView2.getContentType();
            int i12 = contentType == 36 ? 1 : contentType;
            F9.a.b bVar2 = new F9.a.b();
            bVar2.f4114e = true;
            bVar2.f4110a = this.f59090W;
            bVar2.f4116g = zB0;
            bVar2.f4111b = i12;
            bVar2.f4113d = 0L;
            bVar2.f4112c = contentType;
            F9.a aVar = new F9.a(bVar2);
            Z6.f fVar = this.f41694a;
            if (fVar instanceof p120f9.d) {
                p120f9.d dVar = (p120f9.d) fVar;
                List<MediaEntity> list2 = dVar.f58025e;
                int i13 = i11 - 1;
                if (list2 != null && list2.size() > 0 && i13 < list2.size()) {
                    L0.w(dVar, collectionItemView2, K(), new Pair[0]);
                    return;
                }
                long persistentId = collectionItemView2.getPersistentId();
                l lVar3 = dVar.f58023c;
                if (lVar3 != null) {
                    iC = lVar3.c(persistentId);
                } else {
                    WeakReference<l> weakReference = dVar.f58024d;
                    if (weakReference == null || (lVar = weakReference.get()) == null) {
                        i11 = -1;
                    } else {
                        iC = lVar.c(persistentId);
                    }
                }
                i11 = iC;
            }
            BaseActivity context = K();
            L0 l10 = L0.f45981a;
            kotlin.jvm.internal.l.g(context, "context");
            L0.f45981a.getClass();
            L0.A(collectionItemView2, i11, false, aVar, context, null);
            return;
        }
        p120f9.b bVar3 = null;
        if (collectionItemView2.getContentType() != 2 || this.f41695b != null) {
            if (this.f41697d != null) {
                K();
                w0(i11, view, collectionItemView2);
                return;
            }
            if (view.getTag(R.id.metrics_target_type) instanceof ClickEvent.ClickTargetType) {
                ClickEvent.ClickTargetType clickTargetType2 = (ClickEvent.ClickTargetType) view.getTag(R.id.metrics_target_type);
                clickTargetType = clickTargetType2;
                targetName = clickTargetType2.getTargetName();
            } else {
                targetName = null;
                clickTargetType = null;
            }
            if (collectionItemView2.getContentType() == 27) {
                K();
                r.h0(collectionItemView2);
                Z6.f fVar2 = this.f41694a;
                if (fVar2 == null || fVar2.getItemCount() < 1) {
                    L0.u(collectionItemView2, K(), new Pair[0]);
                    return;
                }
                F9.a.b bVar4 = new F9.a.b();
                long j10 = this.f59088U;
                bVar4.f4111b = 26;
                bVar4.f4113d = j10;
                bVar4.f4114e = true;
                bVar4.f4110a = this.f59090W;
                F9.a aVar2 = new F9.a(bVar4);
                BaseActivity context2 = K();
                L0 l11 = L0.f45981a;
                kotlin.jvm.internal.l.g(context2, "context");
                L0.f45981a.getClass();
                L0.A(collectionItemView2, i11, false, aVar2, context2, null);
                return;
            }
            if (collectionItemView2.getContentType() == 30) {
                K();
                r.h0(collectionItemView2);
                L0.u(collectionItemView2, K(), new Pair[0]);
                return;
            }
            if (collectionItemView2.getContentType() == 33) {
                if (!(this instanceof a)) {
                    com.apple.android.music.metrics.b.D(K(), collectionItemView2, L(i11, collectionItemView2), collectionItemView2.getId(), clickTargetType, null);
                    collectionItemView2 = collectionItemView2;
                }
                g0(collectionItemView2, K(), this.f59093Z, view);
                return;
            }
            if (collectionItemView2.getContentType() == 26) {
                if (!(this instanceof a)) {
                    com.apple.android.music.metrics.b.D(K(), collectionItemView2, L(i11, collectionItemView2), collectionItemView2.getId(), clickTargetType, null);
                    collectionItemView2 = collectionItemView2;
                }
                f0((BaseShow) collectionItemView2, K(), view);
                return;
            }
            if (collectionItemView2.getContentType() == 2 && this.f59087T) {
                K();
                r.h0(collectionItemView2);
                L0.u(collectionItemView2, K(), new Pair[0]);
                return;
            } else if (collectionItemView2.getContentType() == 4 && this.f59095b0 == LibrarySections.MADEFORYOU) {
                W(collectionItemView2, i11, true, targetName, null, view, null);
                return;
            } else {
                a0(collectionItemView2, view, i11, null);
                return;
            }
        }
        boolean zB1 = B0();
        F9.a.b bVar5 = new F9.a.b();
        bVar5.f4114e = true;
        bVar5.f4110a = this.f59090W;
        bVar5.f4116g = zB1;
        int i14 = this.f59089V;
        long j11 = this.f59088U;
        bVar5.f4111b = i14;
        bVar5.f4113d = j11;
        bVar5.f4112c = collectionItemView2.getContentType();
        F9.a aVar3 = new F9.a(bVar5);
        Z6.f fVar3 = this.f41694a;
        if ((fVar3 instanceof p120f9.b) && fVar3 != null && (list = (bVar = (p120f9.b) fVar3).f58025e) != null) {
            if (bVar.f58018W == 1) {
                i11--;
            }
            if (list != null && list.size() > 0 && i11 < bVar.f58025e.size()) {
                L0.w(bVar, collectionItemView2, K(), new Pair[0]);
                return;
            }
            long persistentId2 = collectionItemView2.getPersistentId();
            l lVar4 = bVar.f58023c;
            if (lVar4 != null) {
                iC2 = lVar4.c(persistentId2);
            } else {
                WeakReference<l> weakReference2 = bVar.f58024d;
                if (weakReference2 != null && (lVar2 = weakReference2.get()) != null) {
                    iC2 = lVar2.c(persistentId2);
                }
            }
        } else if (fVar3 instanceof p120f9.c) {
            p120f9.c cVar = (p120f9.c) fVar3;
            ArrayList arrayList = cVar.f58039o0;
            if (arrayList != null && arrayList.size() > 0) {
                bVar3 = new p120f9.b(cVar.f58028h, (l) C1330c.b(1, arrayList), (String) null, 0);
            }
            if (bVar3 != null) {
                L0.w(bVar3, collectionItemView2, K(), new Pair[0]);
                return;
            }
            p120f9.c cVar2 = (p120f9.c) this.f41694a;
            if (cVar2.f58037m0 == null || i11 >= cVar2.f58034j0 - 1) {
                iKeyAt = i11 - cVar2.f58018W;
            } else {
                int iBinarySearch = Collections.binarySearch(cVar2.f58037m0, Integer.valueOf(i11));
                if (iBinarySearch < 0) {
                    iBinarySearch = Math.abs(iBinarySearch) - 1;
                }
                iKeyAt = i11 - (cVar2.f58038n0.keyAt(iBinarySearch - 1) + 1);
            }
            iC2 = iKeyAt;
        } else if (fVar3 instanceof p120f9.d) {
            p120f9.d dVar2 = (p120f9.d) fVar3;
            int iBinarySearch2 = Collections.binarySearch(dVar2.f58016U, Integer.valueOf(i11));
            if (iBinarySearch2 < 0) {
                iBinarySearch2 = Math.abs(iBinarySearch2) - 1;
            }
            iC2 = (i11 - iBinarySearch2) - dVar2.f58018W;
        }
        int i15 = iC2;
        K();
        r.h0(collectionItemView2);
        BaseActivity context3 = K();
        L0 l12 = L0.f45981a;
        kotlin.jvm.internal.l.g(context3, "context");
        L0.f45981a.getClass();
        L0.A(collectionItemView2, i15, false, aVar3, context3, null);
    }

    public final void z0(boolean z10) {
        p120f9.b bVar;
        List<MediaEntity> list;
        Long persistentId;
        Z6.f fVar = this.f41694a;
        if (!(fVar instanceof p120f9.b) || (list = (bVar = (p120f9.b) fVar).f58025e) == null || list.isEmpty()) {
            return;
        }
        int i10 = bVar.l;
        if (i10 != 3 && i10 != 5 && i10 != 6 && i10 != 7 && i10 != 8) {
            List<MediaEntity> list2 = bVar.f58025e;
            p120f9.d dVar = new p120f9.d(bVar.f58028h, list2.subList(0, list2.size()), false, true, bVar.f58031x, bVar.l);
            if (!z10) {
                L0.w(dVar, dVar.getItemAtIndex(0), K(), new Pair[0]);
                return;
            }
            CollectionItemView startItem = dVar.getItemAtIndex(0);
            BaseActivity context = K();
            L0 l10 = L0.f45981a;
            kotlin.jvm.internal.l.g(startItem, "startItem");
            kotlin.jvm.internal.l.g(context, "context");
            L0.y(dVar, startItem, true, false, context, null, null, new Pair[0], null, BR.reaction);
            return;
        }
        List<MediaEntity> list3 = bVar.f58025e;
        ArrayList arrayList = new ArrayList();
        for (MediaEntity mediaEntity : list3) {
            if (mediaEntity != null && (persistentId = mediaEntity.getPersistentId()) != null && persistentId.longValue() > 0) {
                arrayList.add(new M6.d(o.w(mediaEntity.getContentType()), M6.d.b.ID_TYPE_PID, mediaEntity.getPersistentId().longValue()));
            }
        }
        F9.a.b bVar2 = new F9.a.b();
        bVar2.f4114e = true;
        int i11 = this.f59089V;
        long j10 = this.f59088U;
        bVar2.f4111b = i11;
        bVar2.f4113d = j10;
        bVar2.f4110a = this.f59090W;
        bVar2.f4112c = y0();
        bVar2.f4115f = arrayList;
        F9.a aVar = new F9.a(bVar2);
        if (z10) {
            L0.L(aVar, K(), null);
        } else {
            L0.z(aVar, K(), null);
        }
    }
}
