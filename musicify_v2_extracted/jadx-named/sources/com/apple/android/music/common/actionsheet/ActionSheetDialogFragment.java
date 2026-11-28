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
import androidx.databinding.C8878g;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9141K;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.common.C11497D0;
import com.apple.android.music.common.C11931r;
import com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment;
import com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView;
import com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.C11934a;
import com.apple.android.music.model.AlbumCollectionItem;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.SleepTimer;
import com.apple.android.music.playback.queue.LookupType;
import com.apple.android.music.utils.C15557f1;
import com.google.android.material.bottomsheet.C17563c;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.Pair;
import kotlin.jvm.internal.C19981l;
import ni.C20883a;
import p025B3.C0230b;
import p083Dh.InterfaceC0873e;
import p1000zh.AbstractC25921g;
import p1000zh.AbstractC25926l;
import p105Eh.EnumC1101b;
import p118F9.C1355a;
import p209Jh.C2922b;
import p209Jh.C2928h;
import p241L8.C3482c;
import p260M7.C3652a;
import p260M7.C3653b;
import p260M7.C3654c;
import p465W7.C7421c;
import p524Z6.C8235b;
import p524Z6.InterfaceC8239f;
import p829q8.AbstractC22070Ld;
import p829q8.AbstractC22418g;
import p865s3.AbstractC23015a;
import p890u3.C23411d;
import p979yh.C25431a;
import vi.InterfaceC23815d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class ActionSheetDialogFragment extends C17563c {

    /* JADX INFO: renamed from: y */
    public static final /* synthetic */ int f41926y = 0;

    /* JADX INFO: renamed from: a */
    public C11663e f41927a;

    /* JADX INFO: renamed from: b */
    public C8235b f41928b;

    /* JADX INFO: renamed from: c */
    public C11931r f41929c;

    /* JADX INFO: renamed from: d */
    public ExclusiveViewPoolEpoxyRecyclerView f41930d;

    /* JADX INFO: renamed from: e */
    public AbstractC22418g f41931e;

    /* JADX INFO: renamed from: f */
    public ActionSheetDialogViewModel f41932f;

    /* JADX INFO: renamed from: g */
    public C2922b f41933g;

    /* JADX INFO: renamed from: j */
    public HashMap<Integer, String> f41935j;

    /* JADX INFO: renamed from: h */
    public int f41934h = -1;

    /* JADX INFO: renamed from: k */
    public final InterfaceC9141K<? super Long> f41936k = new InterfaceC9141K<Long>() { // from class: com.apple.android.music.common.actionsheet.ActionSheetDialogFragment.1
        @Override // androidx.lifecycle.InterfaceC9141K
        public void onChanged(Long l) {
            ActionSheetDialogFragment actionSheetDialogFragment = ActionSheetDialogFragment.this;
            C8235b c8235b = actionSheetDialogFragment.f41928b;
            if (c8235b == null || l == null) {
                return;
            }
            if (actionSheetDialogFragment.f41934h > -1) {
                if (actionSheetDialogFragment.f41935j == null) {
                    actionSheetDialogFragment.f41935j = new HashMap<>();
                }
                ActionSheetDialogFragment actionSheetDialogFragment2 = ActionSheetDialogFragment.this;
                actionSheetDialogFragment2.f41935j.put(Integer.valueOf(actionSheetDialogFragment2.f41934h), String.valueOf(l));
                ActionSheetDialogFragment actionSheetDialogFragment3 = ActionSheetDialogFragment.this;
                C8235b c8235b2 = actionSheetDialogFragment3.f41928b;
                c8235b2.f33741a.m13544d(actionSheetDialogFragment3.f41934h, 1, actionSheetDialogFragment3.f41935j);
            } else {
                c8235b.m13533g();
            }
            int i10 = ActionSheetDialogFragment.this.f41934h;
        }
    };

    /* JADX INFO: renamed from: l */
    public final InterfaceC9141K<? super Pair<Integer, Integer>> f41937l = new InterfaceC9141K<Pair<Integer, Integer>>() { // from class: com.apple.android.music.common.actionsheet.ActionSheetDialogFragment.2
        @Override // androidx.lifecycle.InterfaceC9141K
        public void onChanged(Pair<Integer, Integer> pair) {
            if (ActionSheetDialogFragment.this.f41928b == null || pair == null) {
                return;
            }
            Objects.toString(pair.getFirst());
            ActionSheetDialogFragment actionSheetDialogFragment = ActionSheetDialogFragment.this;
            int i10 = actionSheetDialogFragment.f41934h;
            if (i10 > -1) {
                actionSheetDialogFragment.f41928b.m13534h(i10);
            } else {
                actionSheetDialogFragment.f41928b.m13533g();
            }
        }
    };

    /* JADX INFO: renamed from: x */
    public final InterfaceC9141K<? super Boolean> f41938x = new InterfaceC9141K<Boolean>() { // from class: com.apple.android.music.common.actionsheet.ActionSheetDialogFragment.3
        @Override // androidx.lifecycle.InterfaceC9141K
        public void onChanged(Boolean bool) {
            ActionSheetDialogFragment actionSheetDialogFragment = ActionSheetDialogFragment.this;
            int i10 = actionSheetDialogFragment.f41934h;
            C8235b c8235b = actionSheetDialogFragment.f41928b;
            if (c8235b != null) {
                if (i10 > -1) {
                    c8235b.m13534h(i10);
                } else {
                    c8235b.m13533g();
                }
            }
            ActionSheetDialogFragment.this.f41935j = null;
        }
    };

    /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.ActionSheetDialogFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class C11604a {

        /* JADX INFO: renamed from: a */
        public final CollectionItemView f41939a;

        /* JADX INFO: renamed from: b */
        public boolean f41940b;

        /* JADX INFO: renamed from: c */
        public C1355a f41941c;

        /* JADX INFO: renamed from: d */
        public boolean f41942d;

        /* JADX INFO: renamed from: e */
        public CollectionItemView f41943e;

        /* JADX INFO: renamed from: f */
        public C11625J f41944f;

        /* JADX INFO: renamed from: g */
        public boolean f41945g;

        /* JADX INFO: renamed from: h */
        public boolean f41946h;

        /* JADX INFO: renamed from: i */
        public boolean f41947i;

        /* JADX INFO: renamed from: j */
        public boolean f41948j;

        public C11604a(CollectionItemView collectionItemView) {
            this.f41939a = collectionItemView;
        }
    }

    /* JADX INFO: renamed from: d1 */
    public static ActionSheetDialogFragment m15886d1(C11604a c11604a) {
        ActionSheetDialogFragment actionSheetDialogFragment = new ActionSheetDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable(LookupType.ITEM, c11604a.f41939a);
        bundle.putSerializable("containerItem", c11604a.f41943e);
        bundle.putSerializable("actionSheetCmd", c11604a.f41944f);
        bundle.putSerializable("datasource", null);
        bundle.putBoolean("showPlayButton", c11604a.f41940b);
        bundle.putBoolean("reLookupArtwork", c11604a.f41946h);
        bundle.putBoolean("show_library_mode", c11604a.f41945g);
        bundle.putInt("playbackIndex", -1);
        bundle.putBoolean("userprofile", c11604a.f41942d);
        bundle.putBoolean("playMoreLikeThis", false);
        bundle.putBoolean("userprofile_item_hide", false);
        bundle.putBoolean("show_edit_playlist", c11604a.f41947i);
        bundle.putParcelable("intent_key_filter_by_entity", c11604a.f41941c);
        bundle.putBoolean("is_song_credits", c11604a.f41948j);
        actionSheetDialogFragment.setArguments(bundle);
        return actionSheetDialogFragment;
    }

    @Override // com.google.android.material.bottomsheet.C17563c, androidx.fragment.app.DialogFragment
    public void dismiss() {
        C2922b c2922b = this.f41933g;
        if (c2922b != null) {
            EnumC1101b.m1809a(c2922b);
        }
        super.dismiss();
    }

    @Override // androidx.fragment.app.DialogFragment
    public int getTheme() {
        return R.style.BottomSheetDialogTheme;
    }

    @Override // com.google.android.material.bottomsheet.C17563c, p722k.C19624s, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        DialogC11724v dialogC11724v = new DialogC11724v(getContext(), getTheme());
        Window window = dialogC11724v.getWindow();
        if (window != null) {
            window.setNavigationBarColor(getResources().getColor(R.color.background_color_layer1));
        }
        return dialogC11724v;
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
    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        List<CollectionItemView> list;
        C11931r c11931r;
        C11722t c11722tM15954h;
        boolean z10 = getArguments().getBoolean("showPlayButton", true);
        C9167f0 store = getViewModelStore();
        C9165e0.c factory = getDefaultViewModelProviderFactory();
        AbstractC23015a defaultViewModelCreationExtras = getDefaultViewModelCreationExtras();
        C19981l.m26525g(store, "store");
        C19981l.m26525g(factory, "factory");
        C23411d c23411dM480b = C0230b.m480b(defaultViewModelCreationExtras, "defaultCreationExtras", store, factory, defaultViewModelCreationExtras);
        InterfaceC23815d interfaceC23815dM27454k = C20883a.m27454k(ActionSheetDialogViewModel.class);
        String strMo26514h = interfaceC23815dM27454k.mo26514h();
        if (strMo26514h == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        this.f41932f = (ActionSheetDialogViewModel) c23411dM480b.m29701a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo26514h), interfaceC23815dM27454k);
        C11655a c11655a = new C11655a(z10);
        this.f41931e = (AbstractC22418g) C8878g.m11715d(layoutInflater, R.layout.action_sheet, viewGroup, false, c11655a);
        final CollectionItemView collectionItemView = (CollectionItemView) getArguments().getSerializable(LookupType.ITEM);
        if (collectionItemView instanceof AlbumCollectionItem) {
            AlbumCollectionItem albumCollectionItem = (AlbumCollectionItem) collectionItemView;
            if (!TextUtils.isEmpty(albumCollectionItem.getNonRepresentativeAlbumTitle())) {
                collectionItemView.setTitle(albumCollectionItem.getNonRepresentativeAlbumTitle());
            }
        }
        CollectionItemView collectionItemView2 = (CollectionItemView) getArguments().getSerializable("containerItem");
        C11625J c11625j = (C11625J) getArguments().getSerializable("actionSheetCmd");
        Objects.toString(c11625j);
        if (getArguments().getBoolean("playMoreLikeThis")) {
            AbstractC22418g abstractC22418g = this.f41931e;
            Context context = getContext();
            if (this.f41932f.getDataSource() == null) {
                this.f41932f.setDataSource(new C3653b(context, collectionItemView, C11723u.f42312b));
            }
            ArrayList arrayList = new ArrayList(this.f41932f.getDataSource().f42308c.size());
            arrayList.addAll(this.f41932f.getDataSource().f42308c);
            C3652a c3652a = new C3652a(this, arrayList, collectionItemView, collectionItemView2);
            c3652a.mo15843l(this.f41929c);
            C8235b c8235b = new C8235b(context, this.f41932f.getDataSource(), new C3654c());
            this.f41928b = c8235b;
            c8235b.f28611l = c11655a;
            abstractC22418g.mo28911o0(c3652a);
            this.f41928b.m10771z(c3652a);
            ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView = abstractC22418g.f74104d0;
            this.f41930d = exclusiveViewPoolEpoxyRecyclerView;
            exclusiveViewPoolEpoxyRecyclerView.setLayoutManager(new LinearLayoutManager(1));
            this.f41930d.setAdapter(this.f41928b);
            abstractC22418g.f74098X.setVisibility(8);
        } else {
            AbstractC22418g abstractC22418g2 = this.f41931e;
            final Context context2 = getContext();
            getArguments().getBoolean("userprofile");
            boolean z11 = getArguments().getBoolean("userprofile_item_hide");
            InterfaceC8239f interfaceC8239f = (InterfaceC8239f) getArguments().getSerializable("datasource");
            C1355a c1355a = (C1355a) getArguments().getParcelable("intent_key_filter_by_entity");
            getArguments().getInt("playbackIndex", -1);
            boolean z12 = getArguments().getBoolean("show_library_mode", false);
            boolean z13 = getArguments().getBoolean("show_edit_playlist", false);
            boolean z14 = getArguments().getBoolean("is_song_credits", false);
            if (c1355a == null) {
                c1355a = C1355a.f4117h;
            }
            C1355a c1355a2 = c1355a;
            ActionSheetDialogViewModel actionSheetDialogViewModel = this.f41932f;
            if (actionSheetDialogViewModel != null && actionSheetDialogViewModel.getDataSource() == null && (c11931r = this.f41929c) != null) {
                try {
                    c11722tM15954h = C11723u.m15954h(context2, collectionItemView, collectionItemView2, z11, z13, c11931r, c11625j, z14);
                } catch (Exception unused) {
                    c11722tM15954h = null;
                }
                this.f41932f.setDataSource(c11722tM15954h);
                if (c11722tM15954h != null) {
                    EnumC11600A enumC11600A = EnumC11600A.SLEEP_TIMER;
                    List<InterfaceC11611C> list2 = c11722tM15954h.f42308c;
                    if (list2.contains(enumC11600A)) {
                        this.f41934h = list2.indexOf(enumC11600A) + 1;
                        if (SleepTimer.getInstance(AppleMusicApplication.f38470Q).isSleepTimerSet()) {
                            SleepTimer.Companion companion = SleepTimer.INSTANCE;
                            companion.getOnTickLiveData().observe(this, this.f41936k);
                            companion.getOnPlayerQueueLiveData().observe(this, this.f41937l);
                            companion.getOnFinishLiveData().observe(this, this.f41938x);
                        }
                    }
                }
            }
            ActionSheetDialogViewModel actionSheetDialogViewModel2 = this.f41932f;
            if (actionSheetDialogViewModel2 != null && actionSheetDialogViewModel2.getDataSource() != null) {
                List<InterfaceC11611C> list3 = this.f41932f.getDataSource().f42309d;
                int size = list3 != null ? list3.size() : 0;
                ArrayList arrayList2 = new ArrayList(this.f41932f.getDataSource().f42308c.size() + size);
                arrayList2.addAll(this.f41932f.getDataSource().f42308c);
                if (list3 != null) {
                    arrayList2.addAll(list3);
                }
                C11663e c11663e = new C11663e(this, arrayList2, collectionItemView, collectionItemView2, interfaceC8239f, c1355a2, z12, c11625j);
                this.f41927a = c11663e;
                c11663e.mo15843l(this.f41929c);
                C8235b c8235b2 = new C8235b(context2, this.f41932f.getDataSource(), new C11613E(collectionItemView.getContentType()));
                this.f41928b = c8235b2;
                c8235b2.f28611l = c11655a;
                abstractC22418g2.mo28911o0(this.f41927a);
                this.f41928b.m10771z(this.f41927a);
                ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView2 = abstractC22418g2.f74104d0;
                this.f41930d = exclusiveViewPoolEpoxyRecyclerView2;
                exclusiveViewPoolEpoxyRecyclerView2.setLayoutManager(new LinearLayoutManager(1));
                this.f41930d.setAdapter(this.f41928b);
                this.f41930d.m13472g(new C11610B(context2));
                abstractC22418g2.f74098X.setVisibility(size == 0 ? 8 : 0);
                abstractC22418g2.f74102b0.setImageDrawable(new C3482c(context2.getResources()));
                int i10 = 0;
                while (true) {
                    LinearLayout linearLayout = abstractC22418g2.f74099Y;
                    if (i10 >= linearLayout.getChildCount()) {
                        break;
                    }
                    ((LinearLayout) linearLayout.getChildAt(i10)).setGravity(1);
                    i10++;
                }
                if (size > 0) {
                    C11722t dataSource = this.f41932f.getDataSource();
                    List<InterfaceC11611C> list4 = dataSource.f42309d;
                    if (list4 == null) {
                        list = Collections.EMPTY_LIST;
                    } else {
                        ArrayList arrayList3 = new ArrayList(list4.size());
                        Iterator<InterfaceC11611C> it = list4.iterator();
                        while (it.hasNext()) {
                            arrayList3.add(dataSource.m15946a(dataSource.f42306a, it.next(), dataSource.f42307b));
                        }
                        list = arrayList3;
                    }
                    abstractC22418g2.mo28912p0(list);
                    abstractC22418g2.mo28913q0((arrayList2.size() - this.f41932f.getDataSource().f42309d.size()) + 1);
                }
                AbstractC22070Ld abstractC22070Ld = abstractC22418g2.f74100Z;
                abstractC22070Ld.f72156X.setContentDescription(context2.getString(R.string.love) + context2.getString(R.string.unselected));
                AbstractC22070Ld abstractC22070Ld2 = abstractC22418g2.f74101a0;
                abstractC22070Ld2.f72156X.setContentDescription(context2.getString(R.string.dislike) + context2.getString(R.string.unselected));
                int likeState = collectionItemView.getLikeState();
                if (likeState == 2) {
                    abstractC22070Ld.f31017d.setBackgroundColor(getResources().getColor(R.color.color_primary));
                    abstractC22070Ld.f72157Y.setTintColor(-1);
                    abstractC22070Ld.f72158Z.setTextColor(-1);
                    abstractC22070Ld.f72156X.setContentDescription(context2.getString(R.string.love) + context2.getString(R.string.selected));
                } else if (likeState == 3) {
                    abstractC22070Ld2.f31017d.setBackgroundColor(getResources().getColor(R.color.color_primary));
                    abstractC22070Ld2.f72157Y.setTintColor(-1);
                    abstractC22070Ld2.f72158Z.setTextColor(-1);
                    abstractC22070Ld2.f72156X.setContentDescription(context2.getString(R.string.dislike) + context2.getString(R.string.selected));
                }
                if (this.f41932f.getDataSource().f42310e != null) {
                    for (EnumC11600A enumC11600A2 : this.f41932f.getDataSource().f42310e) {
                        if (this.f41932f.getDataSource().f42308c.contains(enumC11600A2)) {
                            String shortUrl = collectionItemView.getShortUrl();
                            if (shortUrl == null || shortUrl.isEmpty()) {
                                shortUrl = collectionItemView.getUrl();
                            }
                            if (shortUrl == null || shortUrl.isEmpty()) {
                                AbstractC25921g<String> abstractC25921gM9861a = C7421c.m9861a(context2, collectionItemView, false);
                                AbstractC25926l abstractC25926lM31570a = C25431a.m31570a();
                                abstractC25921gM9861a.getClass();
                                this.f41933g = new C2928h(abstractC25921gM9861a, abstractC25926lM31570a).m32271a(new InterfaceC0873e() { // from class: com.apple.android.music.common.actionsheet.w
                                    @Override // p083Dh.InterfaceC0873e
                                    public final void accept(Object obj) {
                                        Context context3;
                                        ActionSheetDialogFragment actionSheetDialogFragment = this.f42323a;
                                        actionSheetDialogFragment.getClass();
                                        collectionItemView.setUrl((String) obj);
                                        HashSet hashSet = new HashSet();
                                        if (actionSheetDialogFragment.f41932f.getDataSource().f42310e == null || (context3 = context2) == null) {
                                            return;
                                        }
                                        for (EnumC11600A enumC11600A3 : actionSheetDialogFragment.f41932f.getDataSource().f42310e) {
                                            hashSet.add(context3.getString(enumC11600A3.titleResourceId));
                                        }
                                        for (int i11 = 0; i11 < actionSheetDialogFragment.f41932f.getDataSource().getItemCount(); i11++) {
                                            if (hashSet.contains(actionSheetDialogFragment.f41932f.getDataSource().getItemAtIndex(i11).getTitle())) {
                                                actionSheetDialogFragment.f41928b.m13534h(i11);
                                            }
                                        }
                                    }
                                }, new C11497D0().m15767a());
                                break;
                            }
                        }
                    }
                }
            }
        }
        C11934a.m16095b(this.f41931e.f74104d0, getViewLifecycleOwner(), null, false, false);
        return this.f41931e.f31017d;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public void onDestroyView() {
        super.onDestroyView();
        ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView = this.f41930d;
        if (exclusiveViewPoolEpoxyRecyclerView != null) {
            exclusiveViewPoolEpoxyRecyclerView.setAdapter(null);
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onResume() {
        if (!(this instanceof ShareLyricsActionSheetFragment) && C15557f1.m19406j(getContext())) {
            Window window = getDialog().getWindow();
            window.setLayout(getResources().getDimensionPixelSize(R.dimen.dialog_width), window.getAttributes().height);
            window.setGravity(17);
        }
        super.onResume();
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        ActionSheetDialogViewModel actionSheetDialogViewModel = this.f41932f;
        if (actionSheetDialogViewModel == null || actionSheetDialogViewModel.getDataSource() != null) {
            return;
        }
        dismissAllowingStateLoss();
    }
}
