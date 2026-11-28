package p670h9;

import android.content.Context;
import android.os.Bundle;
import android.util.Pair;
import android.view.View;
import android.widget.CompoundButton;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.music.R;
import com.apple.android.music.common.C11497D0;
import com.apple.android.music.common.C11931r;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.library.fragments.LibraryDetailsPageFragment;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.model.BaseShow;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.player.C13606L0;
import com.apple.android.music.storeapi.model.UserProfile;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.C19981l;
import p053C9.C0589e;
import p118F9.C1355a;
import p118F9.C1360f;
import p118F9.C1369o;
import p138G8.C1595p;
import p169Hj.C2038d;
import p195J3.C2491c;
import p195J3.C2527u;
import p201J9.InterfaceC2854a;
import p259M6.C3651d;
import p262M9.C3671p;
import p262M9.C3674s;
import p280N6.C3918f;
import p487Xa.C7754c;
import p524Z6.InterfaceC8239f;
import p638f9.C18423b;
import p638f9.C18424c;
import p638f9.C18425d;
import p638f9.C18427f;
import p712ja.C19412Y;

/* JADX INFO: renamed from: h9.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class C18888c extends C11931r {

    /* JADX INFO: renamed from: T */
    public boolean f60647T;

    /* JADX INFO: renamed from: U */
    public long f60648U;

    /* JADX INFO: renamed from: V */
    public int f60649V;

    /* JADX INFO: renamed from: W */
    public boolean f60650W;

    /* JADX INFO: renamed from: X */
    public BitSet f60651X;

    /* JADX INFO: renamed from: Y */
    public boolean f60652Y;

    /* JADX INFO: renamed from: Z */
    public boolean f60653Z;

    /* JADX INFO: renamed from: a0 */
    public boolean f60654a0;

    /* JADX INFO: renamed from: b0 */
    public LibrarySections f60655b0;

    /* JADX INFO: renamed from: c0 */
    public boolean f60656c0;

    public C18888c(Context context, C18423b c18423b, InterfaceC2854a interfaceC2854a, LibraryDetailsPageFragment libraryDetailsPageFragment) {
        super(context, null);
        this.f60649V = 1;
        this.f60651X = new BitSet(2);
        if (interfaceC2854a != null) {
            this.f42888b = interfaceC2854a;
        }
        m25112A0(c18423b);
    }

    /* JADX INFO: renamed from: A0 */
    public final void m25112A0(C18423b c18423b) {
        this.f42887a = c18423b;
        if (c18423b == null) {
            return;
        }
        boolean z10 = c18423b instanceof C18427f;
        if (c18423b.f59573k != null) {
            this.f60654a0 = true;
        }
    }

    /* JADX INFO: renamed from: B0 */
    public final boolean m25113B0() {
        LibrarySections librarySections;
        return this.f60656c0 && (librarySections = this.f60655b0) != null && C19412Y.m25737e(librarySections);
    }

    @Override // com.apple.android.music.common.C11931r
    /* JADX INFO: renamed from: G */
    public final C3674s.a mo16064G(BaseActivity baseActivity, int i10, CollectionItemView collectionItemView, String str, View view) {
        if (this.f60649V == 7 && collectionItemView != null && (C1369o.m2324u(collectionItemView.getContentType()) || C1369o.m2320q(collectionItemView.getContentType()))) {
            this.f42898x = m25115x0();
        }
        C3674s.a aVarMo16064G = super.mo16064G(baseActivity, i10, collectionItemView, str, view);
        String title = collectionItemView.getTitle();
        Bundle bundle = aVarMo16064G.f12519a;
        bundle.putString("intent_key_library_detail_title", title);
        if (this.f60647T) {
            bundle.putBoolean("intent_key_show_albums", true);
        }
        return aVarMo16064G;
    }

    @Override // com.apple.android.music.common.C11931r
    /* JADX INFO: renamed from: S */
    public final boolean mo16071S() {
        return this.f60653Z;
    }

    @Override // com.apple.android.music.common.C11931r, com.apple.android.music.common.InterfaceC11571R0
    /* JADX INFO: renamed from: e */
    public final void mo2727e(CompoundButton compoundButton, boolean z10, CollectionItemView collectionItemView, int i10) {
        if (this.f42888b != null) {
            if (this.f60651X == null) {
                this.f60651X = new BitSet(2);
            }
            if (z10) {
                if (!this.f60651X.get(i10)) {
                    this.f60651X.set(i10);
                    List list = Collections.EMPTY_LIST;
                    if (collectionItemView != null && collectionItemView.getContentType() != 35) {
                        collectionItemView.getTitle();
                        this.f42888b.mo3667E(C0589e.m1173i(collectionItemView), null, -1);
                    }
                }
            } else if (this.f60651X.get(i10)) {
                this.f60651X.clear(i10);
                List list2 = Collections.EMPTY_LIST;
                if (collectionItemView != null && collectionItemView.getContentType() != 35) {
                    collectionItemView.getTitle();
                    this.f42888b.mo3689n(C0589e.m1173i(collectionItemView), null);
                }
            } else {
                List list3 = Collections.EMPTY_LIST;
                if (collectionItemView != null && collectionItemView.getContentType() != 35) {
                    collectionItemView.getTitle();
                    this.f42888b.mo3689n(C0589e.m1173i(collectionItemView), null);
                }
            }
            Objects.toString(this.f60651X);
        }
    }

    @Override // com.apple.android.music.common.C11931r, com.apple.android.music.common.InterfaceC11571R0
    /* JADX INFO: renamed from: h */
    public final void mo15842h(View view) {
        List<MediaEntity> list;
        List<MediaEntity> list2;
        if (view.getId() == R.id.button_play) {
            InterfaceC8239f interfaceC8239f = this.f42887a;
            if ((interfaceC8239f instanceof C18423b) && (list2 = ((C18423b) interfaceC8239f).f59568e) != null && list2.size() > 0) {
                m25117z0(false);
                return;
            }
            InterfaceC8239f interfaceC8239f2 = this.f42887a;
            if ((interfaceC8239f2 instanceof C18423b ? ((C18423b) interfaceC8239f2).f59572j : 0) > 0) {
                boolean zM25113B0 = m25113B0();
                C1355a.b bVar = new C1355a.b();
                bVar.f4129e = true;
                int i10 = this.f60649V;
                long j10 = this.f60648U;
                bVar.f4126b = i10;
                bVar.f4128d = j10;
                bVar.f4125a = this.f60650W;
                bVar.f4131g = zM25113B0;
                bVar.f4127c = m25116y0();
                C13606L0.m17251z(new C1355a(bVar), m16067K(), null);
                return;
            }
            return;
        }
        if (view.getId() != R.id.button_shuffle) {
            super.mo15842h(view);
            return;
        }
        InterfaceC8239f interfaceC8239f3 = this.f42887a;
        if ((interfaceC8239f3 instanceof C18423b) && (list = ((C18423b) interfaceC8239f3).f59568e) != null && list.size() > 0) {
            m25117z0(true);
            return;
        }
        InterfaceC8239f interfaceC8239f4 = this.f42887a;
        if ((interfaceC8239f4 instanceof C18423b ? ((C18423b) interfaceC8239f4).f59572j : 0) > 0) {
            boolean zM25113B1 = m25113B0();
            C1355a.b bVar2 = new C1355a.b();
            bVar2.f4129e = true;
            int i11 = this.f60649V;
            long j11 = this.f60648U;
            bVar2.f4126b = i11;
            bVar2.f4128d = j11;
            bVar2.f4125a = this.f60650W;
            bVar2.f4131g = zM25113B1;
            bVar2.f4127c = m25116y0();
            C13606L0.m17217L(new C1355a(bVar2), m16067K(), null);
        }
    }

    @Override // com.apple.android.music.common.C11931r, p747l7.InterfaceC20132b
    /* JADX INFO: renamed from: m */
    public final boolean mo2730m(int i10) {
        Objects.toString(this.f60651X);
        boolean zMo2730m = super.mo2730m(i10);
        BitSet bitSet = this.f60651X;
        if (bitSet != null && bitSet.get(i10) && !zMo2730m) {
            this.f60651X.clear(i10);
        }
        return zMo2730m;
    }

    @Override // com.apple.android.music.common.C11931r
    /* JADX INFO: renamed from: m0 */
    public final boolean mo2731m0(BaseActivity baseActivity, CollectionItemView collectionItemView) {
        return true;
    }

    @Override // com.apple.android.music.common.C11931r, com.apple.android.music.common.InterfaceC11571R0
    /* JADX INFO: renamed from: s */
    public final boolean mo15846s(int i10, View view, CollectionItemView collectionItemView) {
        if (collectionItemView != null && (C1369o.m2324u(collectionItemView.getContentType()) || C1369o.m2320q(collectionItemView.getContentType()))) {
            this.f42898x = m25115x0();
        }
        if (this.f42890d == null) {
            return super.mo15846s(i10, view, collectionItemView);
        }
        return true;
    }

    /* JADX INFO: renamed from: w0 */
    public final void m25114w0(int i10, View view, CollectionItemView collectionItemView) {
        C3651d c3651dM2306c;
        if (collectionItemView.isFolder()) {
            this.f42890d = this.f42890d;
            this.f42899y++;
            m16077a0(collectionItemView, view, i10, null);
            return;
        }
        C3651d c3651d = new C3651d(MediaLibrary.EnumC10500e.EntityTypeContainer, C3651d.b.ID_TYPE_PID, collectionItemView.getPersistentId());
        c3651d.f12459a.get().setFromCollectionLibrary(this.f42894h);
        C3918f.a aVar = new C3918f.a();
        int[] iArr = new int[1];
        aVar.f13347f = this.f42894h;
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 != null) {
            ((C10503a) mediaLibraryM15114d0).mo15082e(c3651d, new C3918f(aVar)).m32295j(new C1595p(iArr, 8), new C11497D0().m15767a());
            CollectionItemView collectionItemView2 = this.f42890d;
            Objects.toString(this.f42898x);
            c3651d.f12459a.get().setFromCollectionLibrary(this.f42894h);
            C1355a c1355a = this.f42898x;
            if (c1355a != null && (c3651dM2306c = C1369o.m2306c(c1355a)) != null) {
                c3651d.m5650e(Collections.singletonList(c3651dM2306c));
            }
            m16067K();
            UserProfile userProfileM10235c = C7754c.m10235c();
            ((C10503a) C10503a.m15114d0()).m15115T(c3651d, collectionItemView2, userProfileM10235c != null ? userProfileM10235c.getSocialProfileId() : "", true).m32292f(new C18887b(this, c3651d)).m32295j(new C2527u(iArr, collectionItemView), new C11497D0().m15767a());
        }
        int i11 = this.f42899y + 1;
        for (int i12 = 1; i12 < i11; i12++) {
            C2038d.m3383b(view).m6721f();
        }
    }

    /* JADX INFO: renamed from: x0 */
    public final C1355a m25115x0() {
        C1355a.b bVar = new C1355a.b();
        bVar.f4129e = true;
        int i10 = this.f60649V;
        long j10 = this.f60648U;
        bVar.f4126b = i10;
        bVar.f4128d = j10;
        bVar.f4125a = this.f60650W;
        bVar.f4127c = m25116y0();
        return new C1355a(bVar);
    }

    /* JADX INFO: renamed from: y0 */
    public final int m25116y0() {
        if (this.f42887a == null) {
            return 1;
        }
        for (int i10 = 0; i10 < this.f42887a.getItemCount(); i10++) {
            CollectionItemView itemAtIndex = this.f42887a.getItemAtIndex(i10);
            if (itemAtIndex != null) {
                int contentType = itemAtIndex.getContentType();
                if (contentType == 2) {
                    return 2;
                }
                if (C1369o.m2324u(contentType) || C1369o.m2320q(contentType)) {
                    return 1;
                }
            }
        }
        return 1;
    }

    @Override // com.apple.android.music.common.C11931r, com.apple.android.music.common.InterfaceC11571R0
    /* JADX INFO: renamed from: z */
    public final void mo2737z(int i10, View view, CollectionItemView collectionItemView) {
        AbstractC10525l abstractC10525l;
        int iMo15152c;
        String targetName;
        ClickEvent.ClickTargetType clickTargetType;
        int iKeyAt;
        C18423b c18423b;
        List<MediaEntity> list;
        AbstractC10525l abstractC10525l2;
        CollectionItemView collectionItemView2 = collectionItemView;
        if (this.f60654a0) {
            if (i10 == 1) {
                m16067K();
                m25114w0(i10, view, collectionItemView);
                return;
            }
            i10 -= 3;
        }
        int i11 = i10;
        if (this.f60647T && collectionItemView2.getContentType() == 39) {
            if (this.f60652Y) {
                Bundle bundleM2287b = C1360f.m2287b(R.id.shows_fragment, "intent_destination_id");
                bundleM2287b.putString("adamId", collectionItemView2.getId());
                bundleM2287b.putLong("medialibrary_pid", collectionItemView2.getPersistentId());
                bundleM2287b.putString("titleOfPage", collectionItemView2.getSubTitle());
                bundleM2287b.putString("url", collectionItemView2.getUrl());
                C3671p.m5698o(view, bundleM2287b.getInt("intent_destination_id", R.id.destination_none), bundleM2287b);
                return;
            }
            Bundle bundleM2287b2 = C1360f.m2287b(R.id.artist_fragment, "intent_destination_id");
            bundleM2287b2.putString("adamId", collectionItemView2.getId());
            bundleM2287b2.putLong("medialibrary_pid", collectionItemView2.getPersistentId());
            bundleM2287b2.putString("titleOfPage", collectionItemView2.getSubTitle());
            bundleM2287b2.putInt("intent_key_content_type", 6);
            C3671p.m5698o(view, bundleM2287b2.getInt("intent_destination_id", R.id.destination_none), bundleM2287b2);
            return;
        }
        int iMo15152c2 = -1;
        if ((collectionItemView2.getContentType() == 1 || collectionItemView2.getContentType() == 36) && this.f42888b == null) {
            boolean zM25113B0 = m25113B0();
            int contentType = collectionItemView2.getContentType();
            int i12 = contentType == 36 ? 1 : contentType;
            C1355a.b bVar = new C1355a.b();
            bVar.f4129e = true;
            bVar.f4125a = this.f60650W;
            bVar.f4131g = zM25113B0;
            bVar.f4126b = i12;
            bVar.f4128d = 0L;
            bVar.f4127c = contentType;
            C1355a c1355a = new C1355a(bVar);
            InterfaceC8239f interfaceC8239f = this.f42887a;
            if (interfaceC8239f instanceof C18425d) {
                C18425d c18425d = (C18425d) interfaceC8239f;
                List<MediaEntity> list2 = c18425d.f59568e;
                int i13 = i11 - 1;
                if (list2 != null && list2.size() > 0 && i13 < list2.size()) {
                    C13606L0.m17248w(c18425d, collectionItemView2, m16067K(), new Pair[0]);
                    return;
                }
                long persistentId = collectionItemView2.getPersistentId();
                AbstractC10525l abstractC10525l3 = c18425d.f59566c;
                if (abstractC10525l3 != null) {
                    iMo15152c = abstractC10525l3.mo15152c(persistentId);
                } else {
                    WeakReference<AbstractC10525l> weakReference = c18425d.f59567d;
                    if (weakReference == null || (abstractC10525l = weakReference.get()) == null) {
                        i11 = -1;
                    } else {
                        iMo15152c = abstractC10525l.mo15152c(persistentId);
                    }
                }
                i11 = iMo15152c;
            }
            BaseActivity context = m16067K();
            C13606L0 c13606l0 = C13606L0.f47246a;
            C19981l.m26525g(context, "context");
            C13606L0.f47246a.getClass();
            C13606L0.m17206A(collectionItemView2, i11, false, c1355a, context, null);
            return;
        }
        C18423b c18423b2 = null;
        if (collectionItemView2.getContentType() != 2 || this.f42888b != null) {
            if (this.f42890d != null) {
                m16067K();
                m25114w0(i11, view, collectionItemView2);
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
                m16067K();
                C11931r.m16058h0(collectionItemView2);
                InterfaceC8239f interfaceC8239f2 = this.f42887a;
                if (interfaceC8239f2 == null || interfaceC8239f2.getItemCount() < 1) {
                    C13606L0.m17246u(collectionItemView2, m16067K(), new Pair[0]);
                    return;
                }
                C1355a.b bVar2 = new C1355a.b();
                long j10 = this.f60648U;
                bVar2.f4126b = 26;
                bVar2.f4128d = j10;
                bVar2.f4129e = true;
                bVar2.f4125a = this.f60650W;
                C1355a c1355a2 = new C1355a(bVar2);
                BaseActivity context2 = m16067K();
                C13606L0 c13606l1 = C13606L0.f47246a;
                C19981l.m26525g(context2, "context");
                C13606L0.f47246a.getClass();
                C13606L0.m17206A(collectionItemView2, i11, false, c1355a2, context2, null);
                return;
            }
            if (collectionItemView2.getContentType() == 30) {
                m16067K();
                C11931r.m16058h0(collectionItemView2);
                C13606L0.m17246u(collectionItemView2, m16067K(), new Pair[0]);
                return;
            }
            if (collectionItemView2.getContentType() == 33) {
                if (!(this instanceof C18886a)) {
                    EnumC13331b.m16897D(m16067K(), collectionItemView2, mo2725L(i11, collectionItemView2), collectionItemView2.getId(), clickTargetType, null);
                    collectionItemView2 = collectionItemView2;
                }
                m16084g0(collectionItemView2, m16067K(), this.f60653Z, view);
                return;
            }
            if (collectionItemView2.getContentType() == 26) {
                if (!(this instanceof C18886a)) {
                    EnumC13331b.m16897D(m16067K(), collectionItemView2, mo2725L(i11, collectionItemView2), collectionItemView2.getId(), clickTargetType, null);
                    collectionItemView2 = collectionItemView2;
                }
                m16083f0((BaseShow) collectionItemView2, m16067K(), view);
                return;
            }
            if (collectionItemView2.getContentType() == 2 && this.f60647T) {
                m16067K();
                C11931r.m16058h0(collectionItemView2);
                C13606L0.m17246u(collectionItemView2, m16067K(), new Pair[0]);
                return;
            } else if (collectionItemView2.getContentType() == 4 && this.f60655b0 == LibrarySections.MADEFORYOU) {
                m16073W(collectionItemView2, i11, true, targetName, null, view, null);
                return;
            } else {
                m16077a0(collectionItemView2, view, i11, null);
                return;
            }
        }
        boolean zM25113B1 = m25113B0();
        C1355a.b bVar3 = new C1355a.b();
        bVar3.f4129e = true;
        bVar3.f4125a = this.f60650W;
        bVar3.f4131g = zM25113B1;
        int i14 = this.f60649V;
        long j11 = this.f60648U;
        bVar3.f4126b = i14;
        bVar3.f4128d = j11;
        bVar3.f4127c = collectionItemView2.getContentType();
        C1355a c1355a3 = new C1355a(bVar3);
        InterfaceC8239f interfaceC8239f3 = this.f42887a;
        if ((interfaceC8239f3 instanceof C18423b) && interfaceC8239f3 != null && (list = (c18423b = (C18423b) interfaceC8239f3).f59568e) != null) {
            if (c18423b.f59561W == 1) {
                i11--;
            }
            if (list != null && list.size() > 0 && i11 < c18423b.f59568e.size()) {
                C13606L0.m17248w(c18423b, collectionItemView2, m16067K(), new Pair[0]);
                return;
            }
            long persistentId2 = collectionItemView2.getPersistentId();
            AbstractC10525l abstractC10525l4 = c18423b.f59566c;
            if (abstractC10525l4 != null) {
                iMo15152c2 = abstractC10525l4.mo15152c(persistentId2);
            } else {
                WeakReference<AbstractC10525l> weakReference2 = c18423b.f59567d;
                if (weakReference2 != null && (abstractC10525l2 = weakReference2.get()) != null) {
                    iMo15152c2 = abstractC10525l2.mo15152c(persistentId2);
                }
            }
        } else if (interfaceC8239f3 instanceof C18424c) {
            C18424c c18424c = (C18424c) interfaceC8239f3;
            ArrayList arrayList = c18424c.f59583o0;
            if (arrayList != null && arrayList.size() > 0) {
                c18423b2 = new C18423b(c18424c.f59571h, (AbstractC10525l) C2491c.m3973b(1, arrayList), (String) null, 0);
            }
            if (c18423b2 != null) {
                C13606L0.m17248w(c18423b2, collectionItemView2, m16067K(), new Pair[0]);
                return;
            }
            C18424c c18424c2 = (C18424c) this.f42887a;
            if (c18424c2.f59581m0 == null || i11 >= c18424c2.f59578j0 - 1) {
                iKeyAt = i11 - c18424c2.f59561W;
            } else {
                int iBinarySearch = Collections.binarySearch(c18424c2.f59581m0, Integer.valueOf(i11));
                if (iBinarySearch < 0) {
                    iBinarySearch = Math.abs(iBinarySearch) - 1;
                }
                iKeyAt = i11 - (c18424c2.f59582n0.keyAt(iBinarySearch - 1) + 1);
            }
            iMo15152c2 = iKeyAt;
        } else if (interfaceC8239f3 instanceof C18425d) {
            C18425d c18425d2 = (C18425d) interfaceC8239f3;
            int iBinarySearch2 = Collections.binarySearch(c18425d2.f59559U, Integer.valueOf(i11));
            if (iBinarySearch2 < 0) {
                iBinarySearch2 = Math.abs(iBinarySearch2) - 1;
            }
            iMo15152c2 = (i11 - iBinarySearch2) - c18425d2.f59561W;
        }
        int i15 = iMo15152c2;
        m16067K();
        C11931r.m16058h0(collectionItemView2);
        BaseActivity context3 = m16067K();
        C13606L0 c13606l2 = C13606L0.f47246a;
        C19981l.m26525g(context3, "context");
        C13606L0.f47246a.getClass();
        C13606L0.m17206A(collectionItemView2, i15, false, c1355a3, context3, null);
    }

    /* JADX INFO: renamed from: z0 */
    public final void m25117z0(boolean z10) {
        C18423b c18423b;
        List<MediaEntity> list;
        Long persistentId;
        InterfaceC8239f interfaceC8239f = this.f42887a;
        if (!(interfaceC8239f instanceof C18423b) || (list = (c18423b = (C18423b) interfaceC8239f).f59568e) == null || list.isEmpty()) {
            return;
        }
        int i10 = c18423b.f59574l;
        if (i10 != 3 && i10 != 5 && i10 != 6 && i10 != 7 && i10 != 8) {
            List<MediaEntity> list2 = c18423b.f59568e;
            C18425d c18425d = new C18425d(c18423b.f59571h, list2.subList(0, list2.size()), false, true, c18423b.f59575x, c18423b.f59574l);
            if (!z10) {
                C13606L0.m17248w(c18425d, c18425d.getItemAtIndex(0), m16067K(), new Pair[0]);
                return;
            }
            CollectionItemView startItem = c18425d.getItemAtIndex(0);
            BaseActivity context = m16067K();
            C13606L0 c13606l0 = C13606L0.f47246a;
            C19981l.m26525g(startItem, "startItem");
            C19981l.m26525g(context, "context");
            C13606L0.m17250y(c18425d, startItem, true, false, context, null, null, new Pair[0], null, C13449BR.reaction);
            return;
        }
        List<MediaEntity> list3 = c18423b.f59568e;
        ArrayList arrayList = new ArrayList();
        for (MediaEntity mediaEntity : list3) {
            if (mediaEntity != null && (persistentId = mediaEntity.getPersistentId()) != null && persistentId.longValue() > 0) {
                arrayList.add(new C3651d(C1369o.m2326w(mediaEntity.getContentType()), C3651d.b.ID_TYPE_PID, mediaEntity.getPersistentId().longValue()));
            }
        }
        C1355a.b bVar = new C1355a.b();
        bVar.f4129e = true;
        int i11 = this.f60649V;
        long j10 = this.f60648U;
        bVar.f4126b = i11;
        bVar.f4128d = j10;
        bVar.f4125a = this.f60650W;
        bVar.f4127c = m25116y0();
        bVar.f4130f = arrayList;
        C1355a c1355a = new C1355a(bVar);
        if (z10) {
            C13606L0.m17217L(c1355a, m16067K(), null);
        } else {
            C13606L0.m17251z(c1355a, m16067K(), null);
        }
    }
}
