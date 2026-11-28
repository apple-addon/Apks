package com.apple.android.music.browse;

import Qj.l0;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.PopupWindow;
import androidx.lifecycle.C2916n;
import androidx.lifecycle.K;
import androidx.lifecycle.f0;
import androidx.paging.T;
import androidx.paging.V;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;
import com.apple.android.music.common.C3568x;
import com.apple.android.music.common.T0;
import com.apple.android.music.common.w0;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.Link;
import com.apple.android.music.model.TopChartRoomResponse;
import com.apple.android.music.player.C3882a;
import com.apple.android.music.player.C3890e;
import com.apple.android.music.room.BaseRoomFragment;
import com.apple.android.music.room.BaseRoomViewModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p338q8.InterfaceC6171w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class TopChartRoomFragment extends BaseRoomFragment<TopChartRoomResponse> {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final /* synthetic */ int f38342x = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f38343j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public TopChartRoomViewModel f38344k;
    public p010a8.a l;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements a8.d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ArrayList f38345a;

        public a(ArrayList arrayList) {
            this.f38345a = arrayList;
        }

        @Override // a8.d.a
        public final void a(p010a8.a aVar, PopupWindow popupWindow) {
            int i10 = aVar.f28852e;
            TopChartRoomFragment topChartRoomFragment = TopChartRoomFragment.this;
            if (i10 == 1001) {
                M9.p.a(topChartRoomFragment.getContext(), R.id.action_settings);
            } else if (aVar.f28853f) {
                Link link = topChartRoomFragment.f38344k.getChartGenreList().get(aVar.f28852e);
                topChartRoomFragment.f38344k.setRoomUrl(link.getUrl());
                topChartRoomFragment.f38344k.setSelectedChartGenre(link);
                Iterator it = this.f38345a.iterator();
                while (it.hasNext()) {
                    ((p010a8.a) it.next()).f28848a = false;
                }
                aVar.f28848a = true;
                topChartRoomFragment.f38343j = true;
                topChartRoomFragment.f38344k.invalidate();
                topChartRoomFragment.reload();
            }
            popupWindow.dismiss();
        }
    }

    @Override // com.apple.android.music.room.BaseRoomFragment
    public final void B1(w0 w0Var) {
        super.B1(w0Var);
        notifyActivityOfEvent(22, null);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final int getOptionsMenuLayout() {
        return R.menu.menu_browse_navigation;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        super.onCreateOptionsMenu(menu, menuInflater);
        List<Link> chartGenreList = this.f38344k.getChartGenreList();
        Link selectedChartGenre = this.f38344k.getSelectedChartGenre();
        if (chartGenreList == null || chartGenreList.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < chartGenreList.size(); i10++) {
            p010a8.a aVar = new p010a8.a(i10, chartGenreList.get(i10).getTitle());
            aVar.f28853f = true;
            aVar.f28848a = selectedChartGenre.getId().equals(chartGenreList.get(i10).getId());
            arrayList.add(aVar);
        }
        p010a8.a aVar2 = new p010a8.a(-10, R.string.genres);
        this.l = aVar2;
        aVar2.f28850c = arrayList;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.action_overflow) {
            return super.onOptionsItemSelected(menuItem);
        }
        View viewFindViewById = getActivity().findViewById(R.id.action_overflow);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new p010a8.a(1001, getString(R.string.settings)));
        p010a8.a aVar = this.l;
        if (aVar != null) {
            arrayList.add(aVar);
            Iterator it = this.l.f28850c.iterator();
            while (it.hasNext()) {
                arrayList.add((p010a8.a) it.next());
            }
        }
        p010a8.b.a(getContext(), viewFindViewById, arrayList, new a(arrayList));
        return false;
    }

    @Override // com.apple.android.music.room.BaseRoomFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        l0 l0Var = C3890e.f46365g;
        kotlin.jvm.internal.l.g(l0Var, "<this>");
        C2916n.b(l0Var, null, 3).observe(getViewLifecycleOwner(), new K() { // from class: com.apple.android.music.browse.f
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // androidx.lifecycle.K
            public final void onChanged(Object obj) {
                C3882a c3882a = (C3882a) obj;
                int i10 = TopChartRoomFragment.f38342x;
                Z6.e eVar = this.f38369a.f48566c;
                if (eVar != null) {
                    C3882a c3882a2 = eVar.f28225o;
                    eVar.f28225o = c3882a;
                    T tA = eVar.f20916d.a();
                    if (tA == null) {
                        return;
                    }
                    V<T> v9 = tA.f32608d;
                    int size = v9.getSize();
                    for (int i11 = 0; i11 < size; i11++) {
                        CollectionItemView collectionItemView = (CollectionItemView) v9.get(i11);
                        if (collectionItemView != null && c3882a2.d(collectionItemView) != c3882a.d(collectionItemView)) {
                            eVar.f33237a.d(i11, 1, Z6.e.f28224p);
                        }
                    }
                }
            }
        });
    }

    @Override // com.apple.android.music.room.BaseRoomFragment
    public final InterfaceC6171w0 s1() {
        return new d();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.apple.android.music.room.BaseRoomFragment
    public final int u1() {
        return ((w0) ((T0) this.f48570g.getPageResponse().getValue()).f40704c).getItemCount();
    }

    @Override // com.apple.android.music.room.BaseRoomFragment
    public final RecyclerView.m v1(w0 w0Var, boolean z10) {
        if (this.f38343j && z10) {
            return null;
        }
        int contentType = w0Var.getItemAtIndex(0).getContentType();
        return (contentType == 1 || contentType == 42) ? new g(this) : super.v1(w0Var, z10);
    }

    @Override // com.apple.android.music.room.BaseRoomFragment
    public final C3568x y1() {
        return new h(0);
    }

    @Override // com.apple.android.music.room.BaseRoomFragment
    public final BaseRoomViewModel z1() {
        p184ic.b bVar = new p184ic.b(this.metricsPageRenderEvent);
        f0 store = getViewModelStore();
        p374s3.a defaultCreationExtras = getDefaultViewModelCreationExtras();
        kotlin.jvm.internal.l.g(store, "store");
        kotlin.jvm.internal.l.g(defaultCreationExtras, "defaultCreationExtras");
        p413u3.d dVar = new p413u3.d(store, bVar, defaultCreationExtras);
        p445vi.d dVarK = p287ni.a.k(TopChartRoomViewModel.class);
        String strH = dVarK.h();
        if (strH == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        TopChartRoomViewModel topChartRoomViewModel = (TopChartRoomViewModel) dVar.a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strH), dVarK);
        this.f38344k = topChartRoomViewModel;
        return topChartRoomViewModel;
    }
}
