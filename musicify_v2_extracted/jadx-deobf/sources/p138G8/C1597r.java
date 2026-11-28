package p138G8;

import android.util.Log;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.medialibrary.results.C10517d;
import com.apple.android.music.library.LibraryBaseViewModel;
import com.apple.android.music.model.ArtistCollectionItem;
import com.apple.android.music.model.BasePlaybackItem;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.social.fragments.SocialPrivacyConsentFragment;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.C19981l;
import mg.InterfaceC20656a;
import p023B1.C0220e;
import p027B5.C0242c;
import p047C3.C0519d0;
import p047C3.C0549w;
import p047C3.InterfaceC0540o;
import p083Dh.InterfaceC0873e;
import p134G4.C1516L;
import p174I3.C2214e;
import p195J3.InterfaceC2489b;
import p196J4.C2572G2;
import p196J4.C2672a3;
import p196J4.C2745m4;
import p196J4.C2751n4;
import p196J4.C2767q2;
import p331Pg.InterfaceC4661a;
import p331Pg.InterfaceC4662b;
import p661h.InterfaceC18833b;
import p856rg.C22987a;
import p987z3.C25704E;
import p987z3.C25746y;
import p987z3.InterfaceC25705F;
import tg.C23341c;
import tg.C23342d;
import ug.InterfaceC23526a;

/* JADX INFO: renamed from: G8.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1597r implements InterfaceC0873e, C0549w.a, C2672a3.g, InterfaceC0540o, InterfaceC18833b, InterfaceC4661a.a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5155a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f5156b;

    public /* synthetic */ C1597r(InterfaceC2489b.a aVar, C2214e c2214e) {
        this.f5155a = 2;
        this.f5156b = c2214e;
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) throws Throwable {
        switch (this.f5155a) {
            case 0:
                AbstractC10525l it = (AbstractC10525l) obj;
                C19981l.m26525g(it, "it");
                C1603x c1603x = (C1603x) this.f5156b;
                if (c1603x.getWritableDatabase().isOpen()) {
                    it.getItemCount();
                    if (it instanceof C10517d) {
                        C10517d c10517d = (C10517d) it;
                        CollectionItemView collectionItemView = c10517d.f38413f;
                        if (collectionItemView instanceof ArtistCollectionItem) {
                            AbstractC10525l abstractC10525l = c10517d.f38414g;
                            int itemCount = abstractC10525l.getItemCount();
                            for (int i10 = 0; i10 < itemCount; i10++) {
                                CollectionItemView itemAtIndex = abstractC10525l.getItemAtIndex(i10);
                                if (itemAtIndex != null) {
                                    c1603x.m2697w((BasePlaybackItem) itemAtIndex);
                                }
                            }
                            ArtistCollectionItem artistCollectionItem = (ArtistCollectionItem) collectionItemView;
                            artistCollectionItem.getPersistentId();
                            artistCollectionItem.getTitle();
                            artistCollectionItem.getItemCount();
                            c10517d.release();
                        } else {
                            c1603x.m2688k("removeDownloadableArtist ERROR invalid collection EntityType " + collectionItemView);
                        }
                    } else {
                        c1603x.m2688k("removeDownloadableArtist ERROR invalid collection results type");
                    }
                } else {
                    c1603x.m2688k("removeDownloadableArtist ERROR writeDatabase is not open");
                }
                break;
            case 5:
                ((C2751n4) obj).mo4098b((C25704E) this.f5156b);
                break;
            default:
                ((LibraryBaseViewModel) this.f5156b).lambda$updateLibrary$10((Throwable) obj);
                break;
        }
    }

    @Override // p661h.InterfaceC18833b
    /* JADX INFO: renamed from: c */
    public void mo1509c(Object obj) {
        Boolean granted = (Boolean) obj;
        C19981l.m26525g(granted, "granted");
        ((SocialPrivacyConsentFragment) this.f5156b).m19139g1().updateUserPrivacyPreference(true, granted.booleanValue());
    }

    @Override // p331Pg.InterfaceC4661a.a
    /* JADX INFO: renamed from: d */
    public void mo2679d(InterfaceC4662b interfaceC4662b) {
        C22987a c22987a = (C22987a) this.f5156b;
        c22987a.getClass();
        Log.isLoggable("FirebaseCrashlytics", 3);
        InterfaceC20656a interfaceC20656a = (InterfaceC20656a) interfaceC4662b.get();
        C0242c c0242c = new C0242c(interfaceC20656a, 5);
        C0220e c0220e = new C0220e();
        C1516L c1516lMo27220b = interfaceC20656a.mo27220b("clx", c0220e);
        if (c1516lMo27220b == null) {
            Log.isLoggable("FirebaseCrashlytics", 3);
            c1516lMo27220b = interfaceC20656a.mo27220b("crash", c0220e);
        }
        if (c1516lMo27220b != null) {
            Log.isLoggable("FirebaseCrashlytics", 3);
            C23342d c23342d = new C23342d();
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            C23341c c23341c = new C23341c(c0242c);
            synchronized (c22987a) {
                try {
                    Iterator it = c22987a.f76863c.iterator();
                    while (it.hasNext()) {
                        c23342d.mo2678a((InterfaceC23526a) it.next());
                    }
                    c0220e.f760b = c23342d;
                    c0220e.f759a = c23341c;
                    c22987a.f76862b = c23342d;
                    c22987a.f76861a = c23341c;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    @Override // p196J4.C2672a3.g
    /* JADX INFO: renamed from: f */
    public void mo219f(C2767q2.e eVar) {
        C2572G2 c2572g2 = ((C2672a3) this.f5156b).f8482f;
        C2751n4 c2751n4 = c2572g2.f8187t;
        if (C0519d0.m979X(c2751n4, c2572g2.f8183p)) {
            C0519d0.m960E(c2751n4);
        } else {
            if (c2751n4 == null || !c2751n4.mo4110h(1)) {
                return;
            }
            c2751n4.pause();
        }
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        switch (this.f5155a) {
            case 1:
                ((InterfaceC25705F.c) obj).onMediaMetadataChanged((C25746y) this.f5156b);
                break;
            case 2:
                ((InterfaceC2489b) obj).mo3935a((C2214e) this.f5156b);
                break;
            default:
                ((InterfaceC25705F.c) obj).onTracksChanged(((C2745m4) this.f5156b).f8897F);
                break;
        }
    }

    public /* synthetic */ C1597r(Object obj, int i10) {
        this.f5155a = i10;
        this.f5156b = obj;
    }
}
