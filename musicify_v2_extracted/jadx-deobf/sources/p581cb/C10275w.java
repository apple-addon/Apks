package p581cb;

import ai.C8535l;
import ai.C8543t;
import android.content.res.Resources;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import com.apple.android.music.R;
import com.apple.android.music.library.LibraryDetailsViewModel;
import com.apple.android.music.library.fragments.C12749g;
import com.apple.android.music.library.fragments.C12751h;
import com.apple.android.music.library.fragments.LibraryDetailsPageFragment;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.library3.librarypin.C13012j;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p032Ba.C0280C;
import p032Ba.C0293P;
import p212K.C3024k1;
import p368Rb.C5068n;
import p388Sa.C5797e;
import p388Sa.C5809n;
import p424U5.C6630N;
import p438V0.C7017y;
import p568bc.C9916a;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p865s3.AbstractC23015a;
import p876t3.C23264a;
import p876t3.C23265b;
import p920w0.C23995S5;
import p984z0.C25519E1;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: cb.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C10275w implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f37740a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f37741b;

    public /* synthetic */ C10275w(Object obj, int i10) {
        this.f37740a = i10;
        this.f37741b = obj;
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
    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        InterfaceC21222a<Unit> interfaceC21222a;
        Object obj3 = this.f37741b;
        switch (this.f37740a) {
            case 0:
                InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && interfaceC25604n.mo31820j()) {
                    interfaceC25604n.mo31803I();
                } else {
                    C23995S5.m30325b((String) obj3, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC25604n, 0, 0, 262142);
                }
                return Unit.f64582a;
            default:
                InterfaceC25604n interfaceC25604n2 = (InterfaceC25604n) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                    interfaceC25604n2.mo31803I();
                } else {
                    C0280C c0280c = C0280C.f970a;
                    C12751h c12751h = C12751h.f45237a;
                    interfaceC25604n2.mo31810P(-136190828);
                    InterfaceC9169g0 interfaceC9169g0M29555a = C23264a.m29555a(interfaceC25604n2);
                    if (interfaceC9169g0M29555a == null) {
                        throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    }
                    LibraryDetailsViewModel libraryDetailsViewModel = (LibraryDetailsViewModel) C23265b.m29556a(C19965G.f64588a.mo26494b(LibraryDetailsViewModel.class), interfaceC9169g0M29555a, interfaceC9169g0M29555a instanceof InterfaceC9183q ? ((InterfaceC9183q) interfaceC9169g0M29555a).getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b, interfaceC25604n2);
                    InterfaceC25623t0 interfaceC25623t0M16722g = C13012j.m16722g(libraryDetailsViewModel.getInvalidateOptionMenuLiveData(), interfaceC25604n2);
                    LibrarySections detailTypeSection = libraryDetailsViewModel.getDetailTypeSection();
                    LibrarySections librarySectionToShowAlbumSubSection = libraryDetailsViewModel.getLibrarySectionToShowAlbumSubSection();
                    boolean zIsFavoritedArtist = libraryDetailsViewModel.isFavoritedArtist();
                    boolean zShouldShowFavoriteMenuItemFiltersForLibrarySection = libraryDetailsViewModel.shouldShowFavoriteMenuItemFiltersForLibrarySection();
                    Resources resources = (Resources) interfaceC25604n2.mo31835y(AndroidCompositionLocals_androidKt.f30410c);
                    C25519E1 c25519e1 = C5068n.f17225d;
                    long j10 = ((C9916a) interfaceC25604n2.mo31835y(c25519e1)).f36200j;
                    long j11 = ((C9916a) interfaceC25604n2.mo31835y(c25519e1)).f36170J;
                    long j12 = ((C9916a) interfaceC25604n2.mo31835y(c25519e1)).f36216z;
                    boolean zIsOnlyFavoriteFilterActive = libraryDetailsViewModel.isOnlyFavoriteFilterActive();
                    Integer num = (Integer) interfaceC25623t0M16722g.getValue();
                    interfaceC25604n2.mo31810P(1860377092);
                    boolean zMo31809O = interfaceC25604n2.mo31809O(num) | interfaceC25604n2.mo31809O(detailTypeSection) | interfaceC25604n2.mo31809O(librarySectionToShowAlbumSubSection) | interfaceC25604n2.mo31813c(zIsFavoritedArtist) | interfaceC25604n2.mo31813c(zShouldShowFavoriteMenuItemFiltersForLibrarySection) | interfaceC25604n2.mo31809O(resources) | interfaceC25604n2.mo31816f(j10) | interfaceC25604n2.mo31816f(j11) | interfaceC25604n2.mo31816f(j12) | interfaceC25604n2.mo31813c(zIsOnlyFavoriteFilterActive);
                    Object objMo31795A = interfaceC25604n2.mo31795A();
                    InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
                    LibraryDetailsPageFragment libraryDetailsPageFragment = (LibraryDetailsPageFragment) obj3;
                    if (zMo31809O || objMo31795A == c26305a) {
                        C8543t c8543tM11031b = C8535l.m11031b(new C12749g(0));
                        if (detailTypeSection == LibrarySections.PLAYLISTS) {
                            List list = (List) c8543tM11031b.getValue();
                            String string = resources.getString(R.string.new_playlist_button);
                            C19981l.m26524f(string, "getString(...)");
                            list.add(new C0280C.d(string, R.drawable.toolbar_new_playlist, null, null, new C0293P(libraryDetailsPageFragment, 4), 12));
                        }
                        if (librarySectionToShowAlbumSubSection == LibrarySections.ARTISTS) {
                            List list2 = (List) c8543tM11031b.getValue();
                            String string2 = zIsFavoritedArtist ? resources.getString(R.string.ax_toolbar_unfavorite_artist_item_content_description) : resources.getString(R.string.ax_toolbar_favorite_artist_item_content_description);
                            C19981l.m26522d(string2);
                            if (!zIsFavoritedArtist) {
                                j10 = j12;
                            }
                            list2.add(new C0280C.d(string2, R.drawable.ic_navbar_favorite_selected, new C7017y(j10), null, new C3024k1(libraryDetailsPageFragment, 3), 8));
                        }
                        if (zShouldShowFavoriteMenuItemFiltersForLibrarySection) {
                            List list3 = (List) c8543tM11031b.getValue();
                            String string3 = resources.getString(R.string.library_filter_actionsheet_title);
                            C19981l.m26524f(string3, "getString(...)");
                            list3.add(new C0280C.d(string3, libraryDetailsViewModel.resourceForFavoriteFilterStatus(), zIsOnlyFavoriteFilterActive ? new C7017y(j11) : null, libraryDetailsPageFragment.m16484N1() ? new C6630N(libraryDetailsPageFragment, 4) : null, new C5797e(3)));
                        }
                        objMo31795A = c8543tM11031b.isInitialized() ? (List) c8543tM11031b.getValue() : null;
                        interfaceC25604n2.mo31830t(objMo31795A);
                    }
                    List<C0280C.d> list4 = (List) objMo31795A;
                    interfaceC25604n2.mo31804J();
                    interfaceC25604n2.mo31804J();
                    interfaceC25604n2.mo31810P(-2118707413);
                    if (libraryDetailsPageFragment.m16525A1()) {
                        interfaceC25604n2.mo31810P(-2118705192);
                        Object objMo31795A2 = interfaceC25604n2.mo31795A();
                        if (objMo31795A2 == c26305a) {
                            objMo31795A2 = new C5809n(2);
                            interfaceC25604n2.mo31830t(objMo31795A2);
                        }
                        interfaceC25604n2.mo31804J();
                        interfaceC21222a = (InterfaceC21222a) objMo31795A2;
                    } else {
                        interfaceC21222a = null;
                    }
                    interfaceC25604n2.mo31804J();
                    c0280c.m527a(list4, interfaceC21222a, null, null, interfaceC25604n2, 24576, 12);
                }
                return Unit.f64582a;
        }
    }
}
