package com.apple.android.music.common.actionsheet;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.LinearLayout;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.common.D0;
import com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment;
import com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView;
import com.apple.android.music.model.AlbumCollectionItem;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.SleepTimer;
import com.apple.android.music.playback.queue.LookupType;
import com.apple.android.music.utils.f1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.Pair;
import p338q8.AbstractC5900g;
import p338q8.Ld;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class ActionSheetDialogFragment extends com.google.android.material.bottomsheet.c {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final /* synthetic */ int f40737y = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C3413e f40738a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Z6.b f40739b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.apple.android.music.common.r f40740c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ExclusiveViewPoolEpoxyRecyclerView f40741d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public AbstractC5900g f40742e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ActionSheetDialogViewModel f40743f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Jh.b f40744g;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public HashMap<Integer, String> f40746j;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f40745h = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final androidx.lifecycle.K<? super Long> f40747k = new androidx.lifecycle.K<Long>() { // from class: com.apple.android.music.common.actionsheet.ActionSheetDialogFragment.1
        @Override // androidx.lifecycle.K
        public void onChanged(Long l) {
            ActionSheetDialogFragment actionSheetDialogFragment = ActionSheetDialogFragment.this;
            Z6.b bVar = actionSheetDialogFragment.f40739b;
            if (bVar == null || l == null) {
                return;
            }
            if (actionSheetDialogFragment.f40745h > -1) {
                if (actionSheetDialogFragment.f40746j == null) {
                    actionSheetDialogFragment.f40746j = new HashMap<>();
                }
                ActionSheetDialogFragment actionSheetDialogFragment2 = ActionSheetDialogFragment.this;
                actionSheetDialogFragment2.f40746j.put(Integer.valueOf(actionSheetDialogFragment2.f40745h), String.valueOf(l));
                ActionSheetDialogFragment actionSheetDialogFragment3 = ActionSheetDialogFragment.this;
                Z6.b bVar2 = actionSheetDialogFragment3.f40739b;
                bVar2.f33237a.d(actionSheetDialogFragment3.f40745h, 1, actionSheetDialogFragment3.f40746j);
            } else {
                bVar.g();
            }
            int i10 = ActionSheetDialogFragment.this.f40745h;
        }
    };
    public final androidx.lifecycle.K<? super Pair<Integer, Integer>> l = new androidx.lifecycle.K<Pair<Integer, Integer>>() { // from class: com.apple.android.music.common.actionsheet.ActionSheetDialogFragment.2
        @Override // androidx.lifecycle.K
        public void onChanged(Pair<Integer, Integer> pair) {
            if (ActionSheetDialogFragment.this.f40739b == null || pair == null) {
                return;
            }
            Objects.toString(pair.getFirst());
            ActionSheetDialogFragment actionSheetDialogFragment = ActionSheetDialogFragment.this;
            int i10 = actionSheetDialogFragment.f40745h;
            if (i10 > -1) {
                actionSheetDialogFragment.f40739b.h(i10);
            } else {
                actionSheetDialogFragment.f40739b.g();
            }
        }
    };

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final androidx.lifecycle.K<? super Boolean> f40748x = new androidx.lifecycle.K<Boolean>() { // from class: com.apple.android.music.common.actionsheet.ActionSheetDialogFragment.3
        @Override // androidx.lifecycle.K
        public void onChanged(Boolean bool) {
            ActionSheetDialogFragment actionSheetDialogFragment = ActionSheetDialogFragment.this;
            int i10 = actionSheetDialogFragment.f40745h;
            Z6.b bVar = actionSheetDialogFragment.f40739b;
            if (bVar != null) {
                if (i10 > -1) {
                    bVar.h(i10);
                } else {
                    bVar.g();
                }
            }
            ActionSheetDialogFragment.this.f40746j = null;
        }
    };

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final CollectionItemView f40749a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f40750b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public F9.a f40751c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f40752d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public CollectionItemView f40753e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public J f40754f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f40755g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f40756h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f40757i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f40758j;

        public a(CollectionItemView collectionItemView) {
            this.f40749a = collectionItemView;
        }
    }

    public static ActionSheetDialogFragment d1(a aVar) {
        ActionSheetDialogFragment actionSheetDialogFragment = new ActionSheetDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable(LookupType.ITEM, aVar.f40749a);
        bundle.putSerializable("containerItem", aVar.f40753e);
        bundle.putSerializable("actionSheetCmd", aVar.f40754f);
        bundle.putSerializable("datasource", null);
        bundle.putBoolean("showPlayButton", aVar.f40750b);
        bundle.putBoolean("reLookupArtwork", aVar.f40756h);
        bundle.putBoolean("show_library_mode", aVar.f40755g);
        bundle.putInt("playbackIndex", -1);
        bundle.putBoolean("userprofile", aVar.f40752d);
        bundle.putBoolean("playMoreLikeThis", false);
        bundle.putBoolean("userprofile_item_hide", false);
        bundle.putBoolean("show_edit_playlist", aVar.f40757i);
        bundle.putParcelable("intent_key_filter_by_entity", aVar.f40751c);
        bundle.putBoolean("is_song_credits", aVar.f40758j);
        actionSheetDialogFragment.setArguments(bundle);
        return actionSheetDialogFragment;
    }

    @Override // com.google.android.material.bottomsheet.c, androidx.fragment.app.DialogFragment
    public void dismiss() {
        Jh.b bVar = this.f40744g;
        if (bVar != null) {
            Eh.b.a(bVar);
        }
        super.dismiss();
    }

    @Override // androidx.fragment.app.DialogFragment
    public int getTheme() {
        return R.style.BottomSheetDialogTheme;
    }

    @Override // com.google.android.material.bottomsheet.c, p212k.s, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        DialogC3430v dialogC3430v = new DialogC3430v(getContext(), getTheme());
        Window window = dialogC3430v.getWindow();
        if (window != null) {
            window.setNavigationBarColor(getResources().getColor(R.color.background_color_layer1));
        }
        return dialogC3430v;
    }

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
    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        List<CollectionItemView> list;
        com.apple.android.music.common.r rVar;
        C3428t c3428tH;
        boolean z10 = getArguments().getBoolean("showPlayButton", true);
        f0 store = getViewModelStore();
        e0.c factory = getDefaultViewModelProviderFactory();
        p374s3.a defaultViewModelCreationExtras = getDefaultViewModelCreationExtras();
        kotlin.jvm.internal.l.g(store, "store");
        kotlin.jvm.internal.l.g(factory, "factory");
        p413u3.d dVarB = B3.b.b(defaultViewModelCreationExtras, "defaultCreationExtras", store, factory, defaultViewModelCreationExtras);
        p445vi.d dVarK = p287ni.a.k(ActionSheetDialogViewModel.class);
        String strH = dVarK.h();
        if (strH == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        this.f40743f = (ActionSheetDialogViewModel) dVarB.a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strH), dVarK);
        C3409a c3409a = new C3409a(z10);
        this.f40742e = (AbstractC5900g) androidx.databinding.g.d(layoutInflater, R.layout.action_sheet, viewGroup, false, c3409a);
        final CollectionItemView collectionItemView = (CollectionItemView) getArguments().getSerializable(LookupType.ITEM);
        if (collectionItemView instanceof AlbumCollectionItem) {
            AlbumCollectionItem albumCollectionItem = (AlbumCollectionItem) collectionItemView;
            if (!TextUtils.isEmpty(albumCollectionItem.getNonRepresentativeAlbumTitle())) {
                collectionItemView.setTitle(albumCollectionItem.getNonRepresentativeAlbumTitle());
            }
        }
        CollectionItemView collectionItemView2 = (CollectionItemView) getArguments().getSerializable("containerItem");
        J j10 = (J) getArguments().getSerializable("actionSheetCmd");
        Objects.toString(j10);
        if (getArguments().getBoolean("playMoreLikeThis")) {
            AbstractC5900g abstractC5900g = this.f40742e;
            Context context = getContext();
            if (this.f40743f.getDataSource() == null) {
                this.f40743f.setDataSource(new M7.b(context, collectionItemView, C3429u.f41120b));
            }
            ArrayList arrayList = new ArrayList(this.f40743f.getDataSource().f41116c.size());
            arrayList.addAll(this.f40743f.getDataSource().f41116c);
            M7.a aVar = new M7.a(this, arrayList, collectionItemView, collectionItemView2);
            aVar.l(this.f40740c);
            Z6.b bVar = new Z6.b(context, this.f40743f.getDataSource(), new M7.c());
            this.f40739b = bVar;
            bVar.l = c3409a;
            abstractC5900g.o0(aVar);
            this.f40739b.z(aVar);
            ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView = abstractC5900g.f72396d0;
            this.f40741d = exclusiveViewPoolEpoxyRecyclerView;
            exclusiveViewPoolEpoxyRecyclerView.setLayoutManager(new LinearLayoutManager(1));
            this.f40741d.setAdapter(this.f40739b);
            abstractC5900g.f72390X.setVisibility(8);
        } else {
            AbstractC5900g abstractC5900g2 = this.f40742e;
            final Context context2 = getContext();
            getArguments().getBoolean("userprofile");
            boolean z11 = getArguments().getBoolean("userprofile_item_hide");
            Z6.f fVar = (Z6.f) getArguments().getSerializable("datasource");
            F9.a aVar2 = (F9.a) getArguments().getParcelable("intent_key_filter_by_entity");
            getArguments().getInt("playbackIndex", -1);
            boolean z12 = getArguments().getBoolean("show_library_mode", false);
            boolean z13 = getArguments().getBoolean("show_edit_playlist", false);
            boolean z14 = getArguments().getBoolean("is_song_credits", false);
            if (aVar2 == null) {
                aVar2 = F9.a.f4102h;
            }
            F9.a aVar3 = aVar2;
            ActionSheetDialogViewModel actionSheetDialogViewModel = this.f40743f;
            if (actionSheetDialogViewModel != null && actionSheetDialogViewModel.getDataSource() == null && (rVar = this.f40740c) != null) {
                try {
                    c3428tH = C3429u.h(context2, collectionItemView, collectionItemView2, z11, z13, rVar, j10, z14);
                } catch (Exception unused) {
                    c3428tH = null;
                }
                this.f40743f.setDataSource(c3428tH);
                if (c3428tH != null) {
                    A a10 = A.SLEEP_TIMER;
                    List<C> list2 = c3428tH.f41116c;
                    if (list2.contains(a10)) {
                        this.f40745h = list2.indexOf(a10) + 1;
                        if (SleepTimer.getInstance(AppleMusicApplication.f37873Q).isSleepTimerSet()) {
                            SleepTimer.Companion companion = SleepTimer.INSTANCE;
                            companion.getOnTickLiveData().observe(this, this.f40747k);
                            companion.getOnPlayerQueueLiveData().observe(this, this.l);
                            companion.getOnFinishLiveData().observe(this, this.f40748x);
                        }
                    }
                }
            }
            ActionSheetDialogViewModel actionSheetDialogViewModel2 = this.f40743f;
            if (actionSheetDialogViewModel2 != null && actionSheetDialogViewModel2.getDataSource() != null) {
                List<C> list3 = this.f40743f.getDataSource().f41117d;
                int size = list3 != null ? list3.size() : 0;
                ArrayList arrayList2 = new ArrayList(this.f40743f.getDataSource().f41116c.size() + size);
                arrayList2.addAll(this.f40743f.getDataSource().f41116c);
                if (list3 != null) {
                    arrayList2.addAll(list3);
                }
                C3413e c3413e = new C3413e(this, arrayList2, collectionItemView, collectionItemView2, fVar, aVar3, z12, j10);
                this.f40738a = c3413e;
                c3413e.l(this.f40740c);
                Z6.b bVar2 = new Z6.b(context2, this.f40743f.getDataSource(), new E(collectionItemView.getContentType()));
                this.f40739b = bVar2;
                bVar2.l = c3409a;
                abstractC5900g2.o0(this.f40738a);
                this.f40739b.z(this.f40738a);
                ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView2 = abstractC5900g2.f72396d0;
                this.f40741d = exclusiveViewPoolEpoxyRecyclerView2;
                exclusiveViewPoolEpoxyRecyclerView2.setLayoutManager(new LinearLayoutManager(1));
                this.f40741d.setAdapter(this.f40739b);
                this.f40741d.g(new B(context2));
                abstractC5900g2.f72390X.setVisibility(size == 0 ? 8 : 0);
                abstractC5900g2.f72394b0.setImageDrawable(new L8.c(context2.getResources()));
                int i10 = 0;
                while (true) {
                    LinearLayout linearLayout = abstractC5900g2.f72391Y;
                    if (i10 >= linearLayout.getChildCount()) {
                        break;
                    }
                    ((LinearLayout) linearLayout.getChildAt(i10)).setGravity(1);
                    i10++;
                }
                if (size > 0) {
                    C3428t dataSource = this.f40743f.getDataSource();
                    List<C> list4 = dataSource.f41117d;
                    if (list4 == null) {
                        list = Collections.EMPTY_LIST;
                    } else {
                        ArrayList arrayList3 = new ArrayList(list4.size());
                        Iterator<C> it = list4.iterator();
                        while (it.hasNext()) {
                            arrayList3.add(dataSource.a(dataSource.f41114a, it.next(), dataSource.f41115b));
                        }
                        list = arrayList3;
                    }
                    abstractC5900g2.p0(list);
                    abstractC5900g2.q0((arrayList2.size() - this.f40743f.getDataSource().f41117d.size()) + 1);
                }
                Ld ld = abstractC5900g2.f72392Z;
                ld.f70448X.setContentDescription(context2.getString(R.string.love) + context2.getString(R.string.unselected));
                Ld ld2 = abstractC5900g2.f72393a0;
                ld2.f70448X.setContentDescription(context2.getString(R.string.dislike) + context2.getString(R.string.unselected));
                int likeState = collectionItemView.getLikeState();
                if (likeState == 2) {
                    ld.f30564d.setBackgroundColor(getResources().getColor(R.color.color_primary));
                    ld.f70449Y.setTintColor(-1);
                    ld.f70450Z.setTextColor(-1);
                    ld.f70448X.setContentDescription(context2.getString(R.string.love) + context2.getString(R.string.selected));
                } else if (likeState == 3) {
                    ld2.f30564d.setBackgroundColor(getResources().getColor(R.color.color_primary));
                    ld2.f70449Y.setTintColor(-1);
                    ld2.f70450Z.setTextColor(-1);
                    ld2.f70448X.setContentDescription(context2.getString(R.string.dislike) + context2.getString(R.string.selected));
                }
                if (this.f40743f.getDataSource().f41118e != null) {
                    for (A a11 : this.f40743f.getDataSource().f41118e) {
                        if (this.f40743f.getDataSource().f41116c.contains(a11)) {
                            String shortUrl = collectionItemView.getShortUrl();
                            if (shortUrl == null || shortUrl.isEmpty()) {
                                shortUrl = collectionItemView.getUrl();
                            }
                            if (shortUrl == null || shortUrl.isEmpty()) {
                                p522zh.g<String> gVarA = W7.c.a(context2, collectionItemView, false);
                                p522zh.l lVarA = p502yh.a.a();
                                gVarA.getClass();
                                this.f40744g = new Jh.h(gVarA, lVarA).a(new Dh.e() { // from class: com.apple.android.music.common.actionsheet.w
                                    @Override // Dh.e
                                    public final void accept(Object obj) {
                                        Context context3;
                                        ActionSheetDialogFragment actionSheetDialogFragment = this.f41131a;
                                        actionSheetDialogFragment.getClass();
                                        collectionItemView.setUrl((String) obj);
                                        HashSet hashSet = new HashSet();
                                        if (actionSheetDialogFragment.f40743f.getDataSource().f41118e == null || (context3 = context2) == null) {
                                            return;
                                        }
                                        for (A a12 : actionSheetDialogFragment.f40743f.getDataSource().f41118e) {
                                            hashSet.add(context3.getString(a12.titleResourceId));
                                        }
                                        for (int i11 = 0; i11 < actionSheetDialogFragment.f40743f.getDataSource().getItemCount(); i11++) {
                                            if (hashSet.contains(actionSheetDialogFragment.f40743f.getDataSource().getItemAtIndex(i11).getTitle())) {
                                                actionSheetDialogFragment.f40739b.h(i11);
                                            }
                                        }
                                    }
                                }, new D0().a());
                                break;
                            }
                        }
                    }
                }
            }
        }
        com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.a.b(this.f40742e.f72396d0, getViewLifecycleOwner(), null, false, false);
        return this.f40742e.f30564d;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public void onDestroyView() {
        super.onDestroyView();
        ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView = this.f40741d;
        if (exclusiveViewPoolEpoxyRecyclerView != null) {
            exclusiveViewPoolEpoxyRecyclerView.setAdapter(null);
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onResume() {
        if (!(this instanceof ShareLyricsActionSheetFragment) && f1.j(getContext())) {
            Window window = getDialog().getWindow();
            window.setLayout(getResources().getDimensionPixelSize(R.dimen.dialog_width), window.getAttributes().height);
            window.setGravity(17);
        }
        super.onResume();
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        ActionSheetDialogViewModel actionSheetDialogViewModel = this.f40743f;
        if (actionSheetDialogViewModel == null || actionSheetDialogViewModel.getDataSource() != null) {
            return;
        }
        dismissAllowingStateLoss();
    }
}
