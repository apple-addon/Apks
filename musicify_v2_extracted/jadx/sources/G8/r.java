package G8;

import C3.C1004w;
import C3.InterfaceC0997o;
import C3.d0;
import G4.L;
import I3.C1284e;
import J3.InterfaceC1328b;
import J4.C1373a3;
import J4.C1452q2;
import J4.G2;
import J4.m4;
import J4.n4;
import android.util.Log;
import com.apple.android.music.library.LibraryBaseViewModel;
import com.apple.android.music.model.ArtistCollectionItem;
import com.apple.android.music.model.BasePlaybackItem;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.social.fragments.SocialPrivacyConsentFragment;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import p509z3.E;
import p509z3.F;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class r implements Dh.e, C1004w.a, C1373a3.g, InterfaceC0997o, p152h.b, Pg.a.InterfaceC0161a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5117a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5118b;

    public /* synthetic */ r(InterfaceC1328b.a aVar, C1284e c1284e) {
        this.f5117a = 2;
        this.f5118b = c1284e;
    }

    @Override // Dh.e
    public void accept(Object obj) throws Throwable {
        switch (this.f5117a) {
            case 0:
                com.apple.android.medialibrary.results.l it = (com.apple.android.medialibrary.results.l) obj;
                kotlin.jvm.internal.l.g(it, "it");
                x xVar = (x) this.f5118b;
                if (xVar.getWritableDatabase().isOpen()) {
                    it.getItemCount();
                    if (it instanceof com.apple.android.medialibrary.results.d) {
                        com.apple.android.medialibrary.results.d dVar = (com.apple.android.medialibrary.results.d) it;
                        CollectionItemView collectionItemView = dVar.f37818f;
                        if (collectionItemView instanceof ArtistCollectionItem) {
                            com.apple.android.medialibrary.results.l lVar = dVar.f37819g;
                            int itemCount = lVar.getItemCount();
                            for (int i10 = 0; i10 < itemCount; i10++) {
                                CollectionItemView itemAtIndex = lVar.getItemAtIndex(i10);
                                if (itemAtIndex != null) {
                                    xVar.w((BasePlaybackItem) itemAtIndex);
                                }
                            }
                            ArtistCollectionItem artistCollectionItem = (ArtistCollectionItem) collectionItemView;
                            artistCollectionItem.getPersistentId();
                            artistCollectionItem.getTitle();
                            artistCollectionItem.getItemCount();
                            dVar.release();
                        } else {
                            xVar.k("removeDownloadableArtist ERROR invalid collection EntityType " + collectionItemView);
                        }
                    } else {
                        xVar.k("removeDownloadableArtist ERROR invalid collection results type");
                    }
                } else {
                    xVar.k("removeDownloadableArtist ERROR writeDatabase is not open");
                }
                break;
            case 5:
                ((n4) obj).b((E) this.f5118b);
                break;
            default:
                ((LibraryBaseViewModel) this.f5118b).lambda$updateLibrary$10((Throwable) obj);
                break;
        }
    }

    @Override // p152h.b
    public void c(Object obj) {
        Boolean granted = (Boolean) obj;
        kotlin.jvm.internal.l.g(granted, "granted");
        ((SocialPrivacyConsentFragment) this.f5118b).g1().updateUserPrivacyPreference(true, granted.booleanValue());
    }

    @Override // Pg.a.InterfaceC0161a
    public void d(Pg.b bVar) {
        p366rg.a aVar = (p366rg.a) this.f5118b;
        aVar.getClass();
        Log.isLoggable("FirebaseCrashlytics", 3);
        p267mg.a aVar2 = (p267mg.a) bVar.get();
        B5.c cVar = new B5.c(aVar2, 5);
        B1.e eVar = new B1.e();
        L lB = aVar2.b("clx", eVar);
        if (lB == null) {
            Log.isLoggable("FirebaseCrashlytics", 3);
            lB = aVar2.b("crash", eVar);
        }
        if (lB != null) {
            Log.isLoggable("FirebaseCrashlytics", 3);
            p405tg.d dVar = new p405tg.d();
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            p405tg.c cVar2 = new p405tg.c(cVar);
            synchronized (aVar) {
                try {
                    Iterator it = aVar.f75137c.iterator();
                    while (it.hasNext()) {
                        dVar.a((ug.a) it.next());
                    }
                    eVar.f783b = dVar;
                    eVar.f782a = cVar2;
                    aVar.f75136b = dVar;
                    aVar.f75135a = cVar2;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    @Override // J4.C1373a3.g
    public void f(C1452q2.e eVar) {
        G2 g10 = ((C1373a3) this.f5118b).f8389f;
        n4 n4Var = g10.f8095t;
        if (d0.X(n4Var, g10.f8091p)) {
            d0.E(n4Var);
        } else {
            if (n4Var == null || !n4Var.h(1)) {
                return;
            }
            n4Var.pause();
        }
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        switch (this.f5117a) {
            case 1:
                ((F.c) obj).onMediaMetadataChanged((p509z3.y) this.f5118b);
                break;
            case 2:
                ((InterfaceC1328b) obj).a((C1284e) this.f5118b);
                break;
            default:
                ((F.c) obj).onTracksChanged(((m4) this.f5118b).f8795F);
                break;
        }
    }

    public /* synthetic */ r(Object obj, int i10) {
        this.f5117a = i10;
        this.f5118b = obj;
    }
}
