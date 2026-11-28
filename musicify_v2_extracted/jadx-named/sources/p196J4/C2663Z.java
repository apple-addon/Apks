package p196J4;

import android.content.Intent;
import android.net.Uri;
import android.os.RemoteException;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.common.activity.C11763I;
import com.apple.android.music.library.LibraryBaseViewModel;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.player.C13554v;
import com.apple.android.music.playback.player.PlayerTrackSelector;
import com.apple.android.music.search.fragments.viewpager.SearchViewPagerFragment;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.util.Predicate;
import com.google.android.material.tabs.C17681c;
import com.google.android.material.tabs.TabLayout;
import kotlin.jvm.internal.C19981l;
import p047C3.C0519d0;
import p083Dh.InterfaceC0873e;
import p083Dh.InterfaceC0875g;
import p1000zh.AbstractC25927m;
import p147Gh.InterfaceC1703c;
import p230Kh.C3328i;
import p270Mh.C3763q;
import p661h.C18832a;
import p661h.InterfaceC18833b;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: J4.Z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2663Z implements C2694e1.c, C2672a3.g, InterfaceC18833b, InterfaceC0875g, InterfaceC0873e, Predicate, C17681c.b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8453a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f8454b;

    public /* synthetic */ C2663Z(Object obj, int i10) {
        this.f8453a = i10;
        this.f8454b = obj;
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) throws Throwable {
        switch (this.f8453a) {
            case 4:
                AbstractC10525l abstractC10525l = (AbstractC10525l) obj;
                int itemCount = abstractC10525l.getItemCount();
                for (int i10 = 0; i10 < itemCount; i10++) {
                    CollectionItemView itemAtIndex = abstractC10525l.getItemAtIndex(i10);
                    if (itemAtIndex instanceof BaseContentItem) {
                        ((C11763I) this.f8454b).accept((BaseContentItem) itemAtIndex);
                    }
                }
                break;
            default:
                ((LibraryBaseViewModel) this.f8454b).lambda$reinitializeLibrary$7((SVMediaError) obj);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p083Dh.InterfaceC0875g
    /* JADX INFO: renamed from: apply */
    public Object mo32311apply(Object obj) {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 == null) {
            return C3328i.f11205a;
        }
        AbstractC25927m<SVMediaError> abstractC25927mM15140v0 = ((C10503a) mediaLibraryM15114d0).m15140v0((MediaLibrary.EnumC10502g) this.f8454b);
        return abstractC25927mM15140v0 instanceof InterfaceC1703c ? ((InterfaceC1703c) abstractC25927mM15140v0).mo2848a() : new C3763q(abstractC25927mM15140v0);
    }

    @Override // com.google.android.material.tabs.C17681c.b
    /* JADX INFO: renamed from: b */
    public void mo221b(TabLayout.C17675g c17675g, int i10) {
        int i11 = SearchViewPagerFragment.f50344k0;
        SearchViewPagerFragment searchViewPagerFragment = (SearchViewPagerFragment) this.f8454b;
        c17675g.m22525b(i10 == 0 ? searchViewPagerFragment.getString(R.string.search_apple_music_caps) : searchViewPagerFragment.getString(R.string.search_your_library));
    }

    @Override // p661h.InterfaceC18833b
    /* JADX INFO: renamed from: c */
    public void mo1509c(Object obj) {
        C18832a activityResult = (C18832a) obj;
        C19981l.m26525g(activityResult, "activityResult");
        Intent intent = activityResult.f60506b;
        if (intent == null || !intent.hasExtra("imageUri")) {
            return;
        }
        String stringExtra = intent.getStringExtra("imageUri");
        Uri uri = stringExtra != null ? Uri.parse(stringExtra) : null;
        if (uri != null) {
            ((InterfaceC21233l) this.f8454b).invoke(uri);
        }
    }

    @Override // p196J4.C2694e1.c
    /* JADX INFO: renamed from: e */
    public void mo829e(InterfaceC2770r interfaceC2770r, int i10) throws RemoteException {
        interfaceC2770r.mo4404M(((C2694e1) this.f8454b).f8594c, i10);
    }

    @Override // com.google.android.exoplayer2.util.Predicate
    public boolean evaluate(Object obj) {
        return PlayerTrackSelector.lambda$getLosslessAdaptiveVariants$4((C13554v) this.f8454b, (Format) obj);
    }

    @Override // p196J4.C2672a3.g
    /* JADX INFO: renamed from: f */
    public void mo219f(C2767q2.e eVar) {
        C2751n4 c2751n4 = ((C2672a3) this.f8454b).f8482f.f8187t;
        int i10 = C0519d0.f1713a;
        if (c2751n4 == null || !c2751n4.mo4110h(1)) {
            return;
        }
        c2751n4.pause();
    }
}
