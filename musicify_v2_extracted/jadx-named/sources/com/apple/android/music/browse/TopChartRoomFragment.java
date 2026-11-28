package com.apple.android.music.browse;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.PopupWindow;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.C9180n;
import androidx.lifecycle.InterfaceC9141K;
import androidx.paging.AbstractC9299T;
import androidx.paging.C9301V;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;
import com.apple.android.music.common.C11590T0;
import com.apple.android.music.common.C12174w0;
import com.apple.android.music.common.C12175x;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.Link;
import com.apple.android.music.model.TopChartRoomResponse;
import com.apple.android.music.player.C13641a;
import com.apple.android.music.player.C13653e;
import com.apple.android.music.room.BaseRoomFragment;
import com.apple.android.music.room.BaseRoomViewModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import ni.C20883a;
import p262M9.C3671p;
import p355Qj.C4875l0;
import p524Z6.C8238e;
import p547a8.C8440a;
import p547a8.C8441b;
import p547a8.C8443d;
import p694ic.C19138b;
import p829q8.InterfaceC22696w0;
import p865s3.AbstractC23015a;
import p890u3.C23411d;
import vi.InterfaceC23815d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class TopChartRoomFragment extends BaseRoomFragment<TopChartRoomResponse> {

    /* JADX INFO: renamed from: x */
    public static final /* synthetic */ int f39507x = 0;

    /* JADX INFO: renamed from: j */
    public boolean f39508j = false;

    /* JADX INFO: renamed from: k */
    public TopChartRoomViewModel f39509k;

    /* JADX INFO: renamed from: l */
    public C8440a f39510l;

    /* JADX INFO: renamed from: com.apple.android.music.browse.TopChartRoomFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public class C10633a implements C8443d.a {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ArrayList f39511a;

        public C10633a(ArrayList arrayList) {
            this.f39511a = arrayList;
        }

        @Override // p547a8.C8443d.a
        /* JADX INFO: renamed from: a */
        public final void mo10963a(C8440a c8440a, PopupWindow popupWindow) {
            int i10 = c8440a.f29262e;
            TopChartRoomFragment topChartRoomFragment = TopChartRoomFragment.this;
            if (i10 == 1001) {
                C3671p.m5684a(topChartRoomFragment.getContext(), R.id.action_settings);
            } else if (c8440a.f29263f) {
                Link link = topChartRoomFragment.f39509k.getChartGenreList().get(c8440a.f29262e);
                topChartRoomFragment.f39509k.setRoomUrl(link.getUrl());
                topChartRoomFragment.f39509k.setSelectedChartGenre(link);
                Iterator it = this.f39511a.iterator();
                while (it.hasNext()) {
                    ((C8440a) it.next()).f29258a = false;
                }
                c8440a.f29258a = true;
                topChartRoomFragment.f39508j = true;
                topChartRoomFragment.f39509k.invalidate();
                topChartRoomFragment.reload();
            }
            popupWindow.dismiss();
        }
    }

    @Override // com.apple.android.music.room.BaseRoomFragment
    /* JADX INFO: renamed from: B1 */
    public final void mo15237B1(C12174w0 c12174w0) {
        super.mo15237B1(c12174w0);
        notifyActivityOfEvent(22, null);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final int getOptionsMenuLayout() {
        return R.menu.menu_browse_navigation;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        super.onCreateOptionsMenu(menu, menuInflater);
        List<Link> chartGenreList = this.f39509k.getChartGenreList();
        Link selectedChartGenre = this.f39509k.getSelectedChartGenre();
        if (chartGenreList == null || chartGenreList.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < chartGenreList.size(); i10++) {
            C8440a c8440a = new C8440a(i10, chartGenreList.get(i10).getTitle());
            c8440a.f29263f = true;
            c8440a.f29258a = selectedChartGenre.getId().equals(chartGenreList.get(i10).getId());
            arrayList.add(c8440a);
        }
        C8440a c8440a2 = new C8440a(-10, R.string.genres);
        this.f39510l = c8440a2;
        c8440a2.f29260c = arrayList;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.action_overflow) {
            return super.onOptionsItemSelected(menuItem);
        }
        View viewFindViewById = getActivity().findViewById(R.id.action_overflow);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C8440a(1001, getString(R.string.settings)));
        C8440a c8440a = this.f39510l;
        if (c8440a != null) {
            arrayList.add(c8440a);
            Iterator it = this.f39510l.f29260c.iterator();
            while (it.hasNext()) {
                arrayList.add((C8440a) it.next());
            }
        }
        C8441b.m10962a(getContext(), viewFindViewById, arrayList, new C10633a(arrayList));
        return false;
    }

    @Override // com.apple.android.music.room.BaseRoomFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        C4875l0 c4875l0 = C13653e.f47636g;
        C19981l.m26525g(c4875l0, "<this>");
        C9180n.m12819b(c4875l0, null, 3).observe(getViewLifecycleOwner(), new InterfaceC9141K() { // from class: com.apple.android.music.browse.f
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
            @Override // androidx.lifecycle.InterfaceC9141K
            public final void onChanged(Object obj) {
                C13641a c13641a = (C13641a) obj;
                int i10 = TopChartRoomFragment.f39507x;
                C8238e c8238e = this.f39536a.f49926c;
                if (c8238e != null) {
                    C13641a c13641a2 = c8238e.f28627o;
                    c8238e.f28627o = c13641a;
                    AbstractC9299T abstractC9299TM13188a = c8238e.f21180d.m13188a();
                    if (abstractC9299TM13188a == null) {
                        return;
                    }
                    C9301V<T> c9301v = abstractC9299TM13188a.f33104d;
                    int size = c9301v.getSize();
                    for (int i11 = 0; i11 < size; i11++) {
                        CollectionItemView collectionItemView = (CollectionItemView) c9301v.get(i11);
                        if (collectionItemView != null && c13641a2.m17280d(collectionItemView) != c13641a.m17280d(collectionItemView)) {
                            c8238e.f33741a.m13544d(i11, 1, C8238e.f28626p);
                        }
                    }
                }
            }
        });
    }

    @Override // com.apple.android.music.room.BaseRoomFragment
    /* JADX INFO: renamed from: s1 */
    public final InterfaceC22696w0 mo15238s1() {
        return new C10640d();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.apple.android.music.room.BaseRoomFragment
    /* JADX INFO: renamed from: u1 */
    public final int mo15239u1() {
        return ((C12174w0) ((C11590T0) this.f49930g.getPageResponse().getValue()).f41892c).getItemCount();
    }

    @Override // com.apple.android.music.room.BaseRoomFragment
    /* JADX INFO: renamed from: v1 */
    public final RecyclerView.AbstractC9412m mo15240v1(C12174w0 c12174w0, boolean z10) {
        if (this.f39508j && z10) {
            return null;
        }
        int contentType = c12174w0.getItemAtIndex(0).getContentType();
        return (contentType == 1 || contentType == 42) ? new C10643g(this) : super.mo15240v1(c12174w0, z10);
    }

    @Override // com.apple.android.music.room.BaseRoomFragment
    /* JADX INFO: renamed from: y1 */
    public final C12175x mo15241y1() {
        return new C10644h(0);
    }

    @Override // com.apple.android.music.room.BaseRoomFragment
    /* JADX INFO: renamed from: z1 */
    public final BaseRoomViewModel mo15242z1() {
        C19138b c19138b = new C19138b(this.metricsPageRenderEvent);
        C9167f0 store = getViewModelStore();
        AbstractC23015a defaultCreationExtras = getDefaultViewModelCreationExtras();
        C19981l.m26525g(store, "store");
        C19981l.m26525g(defaultCreationExtras, "defaultCreationExtras");
        C23411d c23411d = new C23411d(store, c19138b, defaultCreationExtras);
        InterfaceC23815d interfaceC23815dM27454k = C20883a.m27454k(TopChartRoomViewModel.class);
        String strMo26514h = interfaceC23815dM27454k.mo26514h();
        if (strMo26514h == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        TopChartRoomViewModel topChartRoomViewModel = (TopChartRoomViewModel) c23411d.m29701a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo26514h), interfaceC23815dM27454k);
        this.f39509k = topChartRoomViewModel;
        return topChartRoomViewModel;
    }
}
