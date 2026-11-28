package p057cb;

import Ba.C;
import Ba.P;
import K.k1;
import Rb.n;
import Sa.C2131e;
import Sa.C2140n;
import U5.N;
import V0.C2558y;
import android.content.res.Resources;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.InterfaceC2919q;
import androidx.lifecycle.g0;
import com.apple.android.music.R;
import com.apple.android.music.library.LibraryDetailsViewModel;
import com.apple.android.music.library.fragments.C3624g;
import com.apple.android.music.library.fragments.C3625h;
import com.apple.android.music.library.fragments.LibraryDetailsPageFragment;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.library3.librarypin.j;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.G;
import p020ai.l;
import p020ai.t;
import p308oi.a;
import p308oi.p;
import p393t3.b;
import p446w0.S5;
import p506z0.E1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: cb.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C3193w implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37162a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f37163b;

    public /* synthetic */ C3193w(Object obj, int i10) {
        this.f37162a = i10;
        this.f37163b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        a<Unit> aVar;
        Object obj3 = this.f37163b;
        switch (this.f37162a) {
            case 0:
                InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && interfaceC6988n.j()) {
                    interfaceC6988n.I();
                } else {
                    S5.b((String) obj3, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC6988n, 0, 0, 262142);
                }
                return Unit.f62964a;
            default:
                InterfaceC6988n interfaceC6988n2 = (InterfaceC6988n) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && interfaceC6988n2.j()) {
                    interfaceC6988n2.I();
                } else {
                    C c10 = C.f988a;
                    C3625h c3625h = C3625h.f44011a;
                    interfaceC6988n2.P(-136190828);
                    g0 g0VarA = p393t3.a.a(interfaceC6988n2);
                    if (g0VarA == null) {
                        throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    }
                    LibraryDetailsViewModel libraryDetailsViewModel = (LibraryDetailsViewModel) b.a(G.f62970a.b(LibraryDetailsViewModel.class), g0VarA, g0VarA instanceof InterfaceC2919q ? ((InterfaceC2919q) g0VarA).getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b, interfaceC6988n2);
                    InterfaceC7000t0 interfaceC7000t0G = j.g(libraryDetailsViewModel.getInvalidateOptionMenuLiveData(), interfaceC6988n2);
                    LibrarySections detailTypeSection = libraryDetailsViewModel.getDetailTypeSection();
                    LibrarySections librarySectionToShowAlbumSubSection = libraryDetailsViewModel.getLibrarySectionToShowAlbumSubSection();
                    boolean zIsFavoritedArtist = libraryDetailsViewModel.isFavoritedArtist();
                    boolean zShouldShowFavoriteMenuItemFiltersForLibrarySection = libraryDetailsViewModel.shouldShowFavoriteMenuItemFiltersForLibrarySection();
                    Resources resources = (Resources) interfaceC6988n2.y(AndroidCompositionLocals_androidKt.f29973c);
                    E1 e10 = n.f17009d;
                    long j10 = ((p036bc.a) interfaceC6988n2.y(e10)).f35653j;
                    long j11 = ((p036bc.a) interfaceC6988n2.y(e10)).f35623J;
                    long j12 = ((p036bc.a) interfaceC6988n2.y(e10)).f35667z;
                    boolean zIsOnlyFavoriteFilterActive = libraryDetailsViewModel.isOnlyFavoriteFilterActive();
                    Integer num = (Integer) interfaceC7000t0G.getValue();
                    interfaceC6988n2.P(1860377092);
                    boolean zO = interfaceC6988n2.O(num) | interfaceC6988n2.O(detailTypeSection) | interfaceC6988n2.O(librarySectionToShowAlbumSubSection) | interfaceC6988n2.c(zIsFavoritedArtist) | interfaceC6988n2.c(zShouldShowFavoriteMenuItemFiltersForLibrarySection) | interfaceC6988n2.O(resources) | interfaceC6988n2.f(j10) | interfaceC6988n2.f(j11) | interfaceC6988n2.f(j12) | interfaceC6988n2.c(zIsOnlyFavoriteFilterActive);
                    Object objA = interfaceC6988n2.A();
                    InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
                    LibraryDetailsPageFragment libraryDetailsPageFragment = (LibraryDetailsPageFragment) obj3;
                    if (zO || objA == c0912a) {
                        t tVarB = l.b(new C3624g(0));
                        if (detailTypeSection == LibrarySections.PLAYLISTS) {
                            List list = (List) tVarB.getValue();
                            String string = resources.getString(R.string.new_playlist_button);
                            kotlin.jvm.internal.l.f(string, "getString(...)");
                            list.add(new C.d(string, R.drawable.toolbar_new_playlist, null, null, new P(libraryDetailsPageFragment, 4), 12));
                        }
                        if (librarySectionToShowAlbumSubSection == LibrarySections.ARTISTS) {
                            List list2 = (List) tVarB.getValue();
                            String string2 = zIsFavoritedArtist ? resources.getString(R.string.ax_toolbar_unfavorite_artist_item_content_description) : resources.getString(R.string.ax_toolbar_favorite_artist_item_content_description);
                            kotlin.jvm.internal.l.d(string2);
                            if (!zIsFavoritedArtist) {
                                j10 = j12;
                            }
                            list2.add(new C.d(string2, R.drawable.ic_navbar_favorite_selected, new C2558y(j10), null, new k1(libraryDetailsPageFragment, 3), 8));
                        }
                        if (zShouldShowFavoriteMenuItemFiltersForLibrarySection) {
                            List list3 = (List) tVarB.getValue();
                            String string3 = resources.getString(R.string.library_filter_actionsheet_title);
                            kotlin.jvm.internal.l.f(string3, "getString(...)");
                            list3.add(new C.d(string3, libraryDetailsViewModel.resourceForFavoriteFilterStatus(), zIsOnlyFavoriteFilterActive ? new C2558y(j11) : null, libraryDetailsPageFragment.N1() ? new N(libraryDetailsPageFragment, 4) : null, new C2131e(3)));
                        }
                        objA = tVarB.isInitialized() ? (List) tVarB.getValue() : null;
                        interfaceC6988n2.t(objA);
                    }
                    List<C.d> list4 = (List) objA;
                    interfaceC6988n2.J();
                    interfaceC6988n2.J();
                    interfaceC6988n2.P(-2118707413);
                    if (libraryDetailsPageFragment.A1()) {
                        interfaceC6988n2.P(-2118705192);
                        Object objA2 = interfaceC6988n2.A();
                        if (objA2 == c0912a) {
                            objA2 = new C2140n(2);
                            interfaceC6988n2.t(objA2);
                        }
                        interfaceC6988n2.J();
                        aVar = (a) objA2;
                    } else {
                        aVar = null;
                    }
                    interfaceC6988n2.J();
                    c10.a(list4, aVar, null, null, interfaceC6988n2, 24576, 12);
                }
                return Unit.f62964a;
        }
    }
}
