package p389Sb;

import ai.C8531h;
import ai.C8541r;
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
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p097E9.C1040b;
import p292Nj.C4054H;
import p292Nj.C4059J0;
import p292Nj.InterfaceC4052G;
import p324P9.C4592d;
import p324P9.C4594f;
import p355Qj.C4873k0;
import p355Qj.InterfaceC4866h;
import p803oi.InterfaceC21237p;
import p881t8.EnumC23303d;

/* JADX INFO: renamed from: Sb.o5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.ui.component.TrackActionButtonStateHolder$registerLibraryEvents$1", m24904f = "TrackActionButtonStateHolder.kt", m24905l = {819}, m24906m = "invokeSuspend")
public final class C6114o5 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f20625a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f20626b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C6072i5 f20627c;

    /* JADX INFO: renamed from: Sb.o5$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC4866h {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC4052G f20628a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C6072i5 f20629b;

        public a(InterfaceC4052G interfaceC4052G, C6072i5 c6072i5) {
            this.f20628a = interfaceC4052G;
            this.f20629b = c6072i5;
        }

        @Override // p355Qj.InterfaceC4866h
        public final Object emit(Object obj, Continuation continuation) {
            MediaEntity mediaEntityM8415f;
            MediaEntity mediaEntityM8415f2;
            Attributes attributes;
            AlbumLibraryAttributes albumLibraryAttributes;
            LibraryAttributes libraryAttributes;
            LibraryAttributes libraryAttributes2;
            MediaEntity mediaEntityM8415f3;
            LibraryAttributes libraryAttributes3;
            MediaEntity mediaEntityM8415f4;
            Attributes attributes2;
            LibraryAttributes libraryAttributes4;
            LibraryAttributes libraryAttributes5;
            MediaEntity mediaEntityM8415f5;
            LibraryAttributes libraryAttributes6;
            C4592d c4592d = (C4592d) obj;
            if (!C4054H.m6148g(this.f20628a)) {
                return Unit.f64582a;
            }
            C6072i5 c6072i5 = this.f20629b;
            Object obj2 = c4592d.f15520b;
            Set<EnumC23303d> set = C6072i5.f20474o;
            c6072i5.getClass();
            if (obj2 instanceof AddToLibraryMLAction.AddToLibraryStartMLEvent) {
                if (c6072i5.m8417h((C1040b) obj2)) {
                    c6072i5.m8421l(4, true);
                }
            } else if (obj2 instanceof AddToLibrarySuccessMLEvent) {
                if (c6072i5.m8417h((C1040b) obj2)) {
                    MediaEntity mediaEntityM8415f6 = c6072i5.m8415f();
                    if (mediaEntityM8415f6 != null && (libraryAttributes6 = mediaEntityM8415f6.getLibraryAttributes()) != null) {
                        libraryAttributes6.setInMyLibrary(true);
                    }
                    c6072i5.m8421l(1, false);
                    c6072i5.m8423n(true);
                }
            } else if (!(obj2 instanceof AddToLibraryFailedMLEvent)) {
                if (obj2 instanceof RemoveFromLibraryMLAction.RemoveFromLibraryStartMLEvent) {
                    C1040b c1040b = (C1040b) obj2;
                    if (c6072i5.m8417h(c1040b) || c6072i5.m8416g(c1040b)) {
                        C4059J0 c4059j0 = c6072i5.f20486l;
                        if (c4059j0 != null) {
                            c4059j0.mo6132a(null);
                        }
                        c6072i5.m8421l(4, true);
                    }
                } else if (obj2 instanceof RemoveFromLibrarySuccessMLEvent) {
                    C1040b c1040b2 = (C1040b) obj2;
                    if (c6072i5.m8417h(c1040b2) || c6072i5.m8416g(c1040b2)) {
                        C4059J0 c4059j1 = c6072i5.f20486l;
                        if (c4059j1 != null) {
                            c4059j1.mo6132a(null);
                        }
                        MediaEntity mediaEntityM8415f7 = c6072i5.m8415f();
                        if (mediaEntityM8415f7 != null && (libraryAttributes5 = mediaEntityM8415f7.getLibraryAttributes()) != null) {
                            libraryAttributes5.setInMyLibrary(false);
                        }
                        MediaEntity mediaEntityM8415f8 = c6072i5.m8415f();
                        if (mediaEntityM8415f8 != null && (libraryAttributes4 = mediaEntityM8415f8.getLibraryAttributes()) != null) {
                            libraryAttributes4.setDownloaded(false);
                        }
                        if ((c6072i5.m8415f() instanceof Playlist) && (mediaEntityM8415f4 = c6072i5.m8415f()) != null && (attributes2 = mediaEntityM8415f4.getAttributes()) != null) {
                            attributes2.setPlaylistItemsDownloadedCount(0);
                        }
                        MediaEntity mediaEntityM8415f9 = c6072i5.m8415f();
                        LibraryAttributes libraryAttributes7 = mediaEntityM8415f9 != null ? mediaEntityM8415f9.getLibraryAttributes() : null;
                        albumLibraryAttributes = libraryAttributes7 instanceof AlbumLibraryAttributes ? (AlbumLibraryAttributes) libraryAttributes7 : null;
                        if (albumLibraryAttributes != null) {
                            albumLibraryAttributes.setLibraryItemCount(0);
                            albumLibraryAttributes.setDownloadedItemCount(0);
                        }
                        MediaEntity mediaEntityM8415f10 = c6072i5.m8415f();
                        if (mediaEntityM8415f10 != null && (libraryAttributes3 = mediaEntityM8415f10.getLibraryAttributes()) != null) {
                            libraryAttributes3.setPersistentId(0L);
                        }
                        c6072i5.f20478d.setValue(0L);
                        c6072i5.f20482h = 0L;
                        c6072i5.m8421l(0, false);
                    }
                } else if (obj2 instanceof RemoveFromLibraryFailedMLEvent) {
                    C1040b c1040b3 = (C1040b) obj2;
                    if ((c6072i5.m8417h(c1040b3) || c6072i5.m8416g(c1040b3)) && (mediaEntityM8415f3 = c6072i5.m8415f()) != null) {
                        c6072i5.m8414d(mediaEntityM8415f3);
                    }
                } else if (obj2 instanceof RemoveOfflineAvailableMLAction.C13328a) {
                    C1040b c1040b4 = (C1040b) obj2;
                    if (c6072i5.m8417h(c1040b4) || c6072i5.m8416g(c1040b4)) {
                        c6072i5.m8421l(4, true);
                    }
                } else if (obj2 instanceof RemoveOfflineAvailableSuccessMLEvent) {
                    C1040b c1040b5 = (C1040b) obj2;
                    if (c6072i5.m8417h(c1040b5) || c6072i5.m8416g(c1040b5)) {
                        MediaEntity mediaEntityM8415f11 = c6072i5.m8415f();
                        if (mediaEntityM8415f11 != null && (libraryAttributes2 = mediaEntityM8415f11.getLibraryAttributes()) != null) {
                            libraryAttributes2.setInMyLibrary(true);
                        }
                        MediaEntity mediaEntityM8415f12 = c6072i5.m8415f();
                        if (mediaEntityM8415f12 != null && (libraryAttributes = mediaEntityM8415f12.getLibraryAttributes()) != null) {
                            libraryAttributes.setDownloaded(false);
                        }
                        MediaEntity mediaEntityM8415f13 = c6072i5.m8415f();
                        if (mediaEntityM8415f13 instanceof Album) {
                            MediaEntity mediaEntityM8415f14 = c6072i5.m8415f();
                            LibraryAttributes libraryAttributes8 = mediaEntityM8415f14 != null ? mediaEntityM8415f14.getLibraryAttributes() : null;
                            albumLibraryAttributes = libraryAttributes8 instanceof AlbumLibraryAttributes ? (AlbumLibraryAttributes) libraryAttributes8 : null;
                            if (albumLibraryAttributes != null) {
                                albumLibraryAttributes.setDownloadedItemCount(0);
                            }
                        } else if ((mediaEntityM8415f13 instanceof Playlist) && (mediaEntityM8415f2 = c6072i5.m8415f()) != null && (attributes = mediaEntityM8415f2.getAttributes()) != null) {
                            attributes.setPlaylistItemsDownloadedCount(0);
                        }
                        c6072i5.m8421l(1, false);
                    }
                } else if (obj2 instanceof RemoveOfflineAvailableMLAction.RemoveOfflineAvailableFailedMLEvent) {
                    C1040b c1040b6 = (C1040b) obj2;
                    if ((c6072i5.m8417h(c1040b6) || c6072i5.m8416g(c1040b6)) && (mediaEntityM8415f = c6072i5.m8415f()) != null) {
                        c6072i5.m8414d(mediaEntityM8415f);
                    }
                }
            } else if (c6072i5.m8417h((C1040b) obj2) && (mediaEntityM8415f5 = c6072i5.m8415f()) != null) {
                c6072i5.m8414d(mediaEntityM8415f5);
            }
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6114o5(C6072i5 c6072i5, Continuation<? super C6114o5> continuation) {
        super(2, continuation);
        this.f20627c = c6072i5;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C6114o5 c6114o5 = new C6114o5(this.f20627c, continuation);
        c6114o5.f20626b = obj;
        return c6114o5;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C6114o5) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f20625a;
        try {
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4052G interfaceC4052G = (InterfaceC4052G) this.f20626b;
                C4594f.f15522a.getClass();
                C4873k0 c4873k0 = C4594f.f15532k;
                a aVar = new a(interfaceC4052G, this.f20627c);
                this.f20625a = 1;
                if (c4873k0.f16331a.collect(aVar, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            throw new C8531h();
        } catch (Exception unused) {
            return Unit.f64582a;
        }
    }
}
