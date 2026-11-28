package J4;

import android.content.Intent;
import android.net.Uri;
import android.os.RemoteException;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.library.LibraryBaseViewModel;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.player.PlayerTrackSelector;
import com.apple.android.music.search.fragments.viewpager.SearchViewPagerFragment;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.util.Predicate;
import com.google.android.material.tabs.TabLayout;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Z implements C1391e1.c, C1373a3.g, p152h.b, Dh.g, Dh.e, Predicate, com.google.android.material.tabs.c.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8360a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8361b;

    public /* synthetic */ Z(Object obj, int i10) {
        this.f8360a = i10;
        this.f8361b = obj;
    }

    @Override // Dh.e
    public void accept(Object obj) throws Throwable {
        switch (this.f8360a) {
            case 4:
                com.apple.android.medialibrary.results.l lVar = (com.apple.android.medialibrary.results.l) obj;
                int itemCount = lVar.getItemCount();
                for (int i10 = 0; i10 < itemCount; i10++) {
                    CollectionItemView itemAtIndex = lVar.getItemAtIndex(i10);
                    if (itemAtIndex instanceof BaseContentItem) {
                        ((com.apple.android.music.common.activity.I) this.f8361b).accept((BaseContentItem) itemAtIndex);
                    }
                }
                break;
            default:
                ((LibraryBaseViewModel) this.f8361b).lambda$reinitializeLibrary$7((SVMediaError) obj);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public Object mo3apply(Object obj) {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 == null) {
            return Kh.i.f11080a;
        }
        p522zh.m<SVMediaError> mVarV0 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).v0((MediaLibrary.g) this.f8361b);
        return mVarV0 instanceof Gh.c ? ((Gh.c) mVarV0).a() : new Mh.q(mVarV0);
    }

    @Override // com.google.android.material.tabs.c.b
    public void b(TabLayout.g gVar, int i10) {
        int i11 = SearchViewPagerFragment.f48977k0;
        SearchViewPagerFragment searchViewPagerFragment = (SearchViewPagerFragment) this.f8361b;
        gVar.b(i10 == 0 ? searchViewPagerFragment.getString(R.string.search_apple_music_caps) : searchViewPagerFragment.getString(R.string.search_your_library));
    }

    @Override // p152h.b
    public void c(Object obj) {
        p152h.a activityResult = (p152h.a) obj;
        kotlin.jvm.internal.l.g(activityResult, "activityResult");
        Intent intent = activityResult.f58946b;
        if (intent == null || !intent.hasExtra("imageUri")) {
            return;
        }
        String stringExtra = intent.getStringExtra("imageUri");
        Uri uri = stringExtra != null ? Uri.parse(stringExtra) : null;
        if (uri != null) {
            ((p308oi.l) this.f8361b).invoke(uri);
        }
    }

    @Override // J4.C1391e1.c
    public void e(r rVar, int i10) throws RemoteException {
        rVar.M(((C1391e1) this.f8361b).f8499c, i10);
    }

    @Override // com.google.android.exoplayer2.util.Predicate
    public boolean evaluate(Object obj) {
        return PlayerTrackSelector.lambda$getLosslessAdaptiveVariants$4((com.apple.android.music.playback.player.v) this.f8361b, (Format) obj);
    }

    @Override // J4.C1373a3.g
    public void f(C1452q2.e eVar) {
        n4 n4Var = ((C1373a3) this.f8361b).f8389f.f8095t;
        int i10 = C3.d0.f1720a;
        if (n4Var == null || !n4Var.h(1)) {
            return;
        }
        n4Var.pause();
    }
}
