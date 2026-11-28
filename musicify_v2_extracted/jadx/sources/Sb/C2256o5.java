package Sb;

import Qj.InterfaceC1833h;
import com.apple.android.music.mediaapi.models.Album;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Playlist;
import com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.medialibrary.actions.AddToLibraryMLAction;
import com.apple.android.music.medialibrary.actions.RemoveFromLibraryMLAction;
import com.apple.android.music.medialibrary.actions.RemoveOfflineAvailableMLAction;
import com.apple.android.music.medialibrary.events.AddToLibraryFailedMLEvent;
import com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent;
import com.apple.android.music.medialibrary.events.RemoveFromLibraryFailedMLEvent;
import com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent;
import com.apple.android.music.medialibrary.events.RemoveOfflineAvailableSuccessMLEvent;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: Sb.o5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.ui.component.TrackActionButtonStateHolder$registerLibraryEvents$1", f = "TrackActionButtonStateHolder.kt", l = {819}, m = "invokeSuspend")
public final class C2256o5 extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f20364a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f20365b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C2214i5 f20366c;

    /* JADX INFO: renamed from: Sb.o5$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Nj.G f20367a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ C2214i5 f20368b;

        public a(Nj.G g10, C2214i5 c2214i5) {
            this.f20367a = g10;
            this.f20368b = c2214i5;
        }

        @Override // Qj.InterfaceC1833h
        public final Object emit(Object obj, Continuation continuation) {
            MediaEntity mediaEntityF;
            MediaEntity mediaEntityF2;
            Attributes attributes;
            AlbumLibraryAttributes albumLibraryAttributes;
            LibraryAttributes libraryAttributes;
            LibraryAttributes libraryAttributes2;
            MediaEntity mediaEntityF3;
            LibraryAttributes libraryAttributes3;
            MediaEntity mediaEntityF4;
            Attributes attributes2;
            LibraryAttributes libraryAttributes4;
            LibraryAttributes libraryAttributes5;
            MediaEntity mediaEntityF5;
            LibraryAttributes libraryAttributes6;
            P9.d dVar = (P9.d) obj;
            if (!Nj.H.g(this.f20367a)) {
                return Unit.f62964a;
            }
            C2214i5 c2214i5 = this.f20368b;
            Object obj2 = dVar.f15331b;
            Set<p398t8.d> set = C2214i5.f20215o;
            c2214i5.getClass();
            if (obj2 instanceof AddToLibraryMLAction.AddToLibraryStartMLEvent) {
                if (c2214i5.h((E9.b) obj2)) {
                    c2214i5.l(4, true);
                }
            } else if (obj2 instanceof AddToLibrarySuccessMLEvent) {
                if (c2214i5.h((E9.b) obj2)) {
                    MediaEntity mediaEntityF6 = c2214i5.f();
                    if (mediaEntityF6 != null && (libraryAttributes6 = mediaEntityF6.getLibraryAttributes()) != null) {
                        libraryAttributes6.setInMyLibrary(true);
                    }
                    c2214i5.l(1, false);
                    c2214i5.n(true);
                }
            } else if (!(obj2 instanceof AddToLibraryFailedMLEvent)) {
                if (obj2 instanceof RemoveFromLibraryMLAction.RemoveFromLibraryStartMLEvent) {
                    E9.b bVar = (E9.b) obj2;
                    if (c2214i5.h(bVar) || c2214i5.g(bVar)) {
                        Nj.J0 j10 = c2214i5.l;
                        if (j10 != null) {
                            j10.a(null);
                        }
                        c2214i5.l(4, true);
                    }
                } else if (obj2 instanceof RemoveFromLibrarySuccessMLEvent) {
                    E9.b bVar2 = (E9.b) obj2;
                    if (c2214i5.h(bVar2) || c2214i5.g(bVar2)) {
                        Nj.J0 j11 = c2214i5.l;
                        if (j11 != null) {
                            j11.a(null);
                        }
                        MediaEntity mediaEntityF7 = c2214i5.f();
                        if (mediaEntityF7 != null && (libraryAttributes5 = mediaEntityF7.getLibraryAttributes()) != null) {
                            libraryAttributes5.setInMyLibrary(false);
                        }
                        MediaEntity mediaEntityF8 = c2214i5.f();
                        if (mediaEntityF8 != null && (libraryAttributes4 = mediaEntityF8.getLibraryAttributes()) != null) {
                            libraryAttributes4.setDownloaded(false);
                        }
                        if ((c2214i5.f() instanceof Playlist) && (mediaEntityF4 = c2214i5.f()) != null && (attributes2 = mediaEntityF4.getAttributes()) != null) {
                            attributes2.setPlaylistItemsDownloadedCount(0);
                        }
                        MediaEntity mediaEntityF9 = c2214i5.f();
                        LibraryAttributes libraryAttributes7 = mediaEntityF9 != null ? mediaEntityF9.getLibraryAttributes() : null;
                        albumLibraryAttributes = libraryAttributes7 instanceof AlbumLibraryAttributes ? (AlbumLibraryAttributes) libraryAttributes7 : null;
                        if (albumLibraryAttributes != null) {
                            albumLibraryAttributes.setLibraryItemCount(0);
                            albumLibraryAttributes.setDownloadedItemCount(0);
                        }
                        MediaEntity mediaEntityF10 = c2214i5.f();
                        if (mediaEntityF10 != null && (libraryAttributes3 = mediaEntityF10.getLibraryAttributes()) != null) {
                            libraryAttributes3.setPersistentId(0L);
                        }
                        c2214i5.f20219d.setValue(0L);
                        c2214i5.f20223h = 0L;
                        c2214i5.l(0, false);
                    }
                } else if (obj2 instanceof RemoveFromLibraryFailedMLEvent) {
                    E9.b bVar3 = (E9.b) obj2;
                    if ((c2214i5.h(bVar3) || c2214i5.g(bVar3)) && (mediaEntityF3 = c2214i5.f()) != null) {
                        c2214i5.d(mediaEntityF3);
                    }
                } else if (obj2 instanceof RemoveOfflineAvailableMLAction.a) {
                    E9.b bVar4 = (E9.b) obj2;
                    if (c2214i5.h(bVar4) || c2214i5.g(bVar4)) {
                        c2214i5.l(4, true);
                    }
                } else if (obj2 instanceof RemoveOfflineAvailableSuccessMLEvent) {
                    E9.b bVar5 = (E9.b) obj2;
                    if (c2214i5.h(bVar5) || c2214i5.g(bVar5)) {
                        MediaEntity mediaEntityF11 = c2214i5.f();
                        if (mediaEntityF11 != null && (libraryAttributes2 = mediaEntityF11.getLibraryAttributes()) != null) {
                            libraryAttributes2.setInMyLibrary(true);
                        }
                        MediaEntity mediaEntityF12 = c2214i5.f();
                        if (mediaEntityF12 != null && (libraryAttributes = mediaEntityF12.getLibraryAttributes()) != null) {
                            libraryAttributes.setDownloaded(false);
                        }
                        MediaEntity mediaEntityF13 = c2214i5.f();
                        if (mediaEntityF13 instanceof Album) {
                            MediaEntity mediaEntityF14 = c2214i5.f();
                            LibraryAttributes libraryAttributes8 = mediaEntityF14 != null ? mediaEntityF14.getLibraryAttributes() : null;
                            albumLibraryAttributes = libraryAttributes8 instanceof AlbumLibraryAttributes ? (AlbumLibraryAttributes) libraryAttributes8 : null;
                            if (albumLibraryAttributes != null) {
                                albumLibraryAttributes.setDownloadedItemCount(0);
                            }
                        } else if ((mediaEntityF13 instanceof Playlist) && (mediaEntityF2 = c2214i5.f()) != null && (attributes = mediaEntityF2.getAttributes()) != null) {
                            attributes.setPlaylistItemsDownloadedCount(0);
                        }
                        c2214i5.l(1, false);
                    }
                } else if (obj2 instanceof RemoveOfflineAvailableMLAction.RemoveOfflineAvailableFailedMLEvent) {
                    E9.b bVar6 = (E9.b) obj2;
                    if ((c2214i5.h(bVar6) || c2214i5.g(bVar6)) && (mediaEntityF = c2214i5.f()) != null) {
                        c2214i5.d(mediaEntityF);
                    }
                }
            } else if (c2214i5.h((E9.b) obj2) && (mediaEntityF5 = c2214i5.f()) != null) {
                c2214i5.d(mediaEntityF5);
            }
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2256o5(C2214i5 c2214i5, Continuation<? super C2256o5> continuation) {
        super(2, continuation);
        this.f20366c = c2214i5;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C2256o5 c2256o5 = new C2256o5(this.f20366c, continuation);
        c2256o5.f20365b = obj;
        return c2256o5;
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((C2256o5) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f20364a;
        try {
            if (i10 == 0) {
                p020ai.r.b(obj);
                Nj.G g10 = (Nj.G) this.f20365b;
                P9.f.f15333a.getClass();
                Qj.k0 k0Var = P9.f.f15343k;
                a aVar2 = new a(g10, this.f20366c);
                this.f20364a = 1;
                if (k0Var.f16132a.collect(aVar2, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            throw new p020ai.h();
        } catch (Exception unused) {
            return Unit.f62964a;
        }
    }
}
