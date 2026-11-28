package p389Sb;

import ai.C8537n;
import android.content.Context;
import com.apple.android.music.collection2.fragment.AlbumPageFragment;
import com.apple.android.music.common.actionsheet.ActionSheetDialogFragment;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.Album;
import com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.social.fragments.SocialEditProfileFragment;
import kotlin.Unit;
import p007A7.C0089b;
import p118F9.C1355a;
import p648g0.C18596b;
import p682i0.InterfaceC19036h;
import p757m1.InterfaceC20458A;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: Sb.G2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C5867G2 implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19757a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f19758b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f19759c;

    public /* synthetic */ C5867G2(Object obj, int i10, Object obj2) {
        this.f19757a = i10;
        this.f19758b = obj;
        this.f19759c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        Object obj = this.f19759c;
        Object obj2 = this.f19758b;
        switch (this.f19757a) {
            case 0:
                ((InterfaceC21233l) obj2).invoke((C0089b) obj);
                return Unit.f64582a;
            case 1:
                int i10 = AlbumPageFragment.f40849k;
                Album album = (Album) ((InterfaceC25623t0) obj).getValue();
                AlbumPageFragment albumPageFragment = (AlbumPageFragment) obj2;
                if (album != null) {
                    Context context = albumPageFragment.getContext();
                    if (context != null) {
                        EnumC13331b.m16923v(context, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.ACTION_SHEET, album.getId(), null);
                    }
                    boolean z10 = albumPageFragment.m15607y1().getLaunchMode() == 1;
                    LibraryAttributes libraryAttributes = album.getLibraryAttributes();
                    AlbumLibraryAttributes albumLibraryAttributes = libraryAttributes instanceof AlbumLibraryAttributes ? (AlbumLibraryAttributes) libraryAttributes : null;
                    if (albumLibraryAttributes != null) {
                        albumLibraryAttributes.setStrictLibraryInstance(z10);
                    }
                    CollectionItemView collectionItemView = album.toCollectionItemView(null, false);
                    BaseContentItem baseContentItem = collectionItemView instanceof BaseContentItem ? (BaseContentItem) collectionItemView : null;
                    if (baseContentItem != null) {
                        int i11 = AlbumPageFragment.C11184k.f40914b[albumPageFragment.m15607y1().getActionButtonState().getValue().f40789a.ordinal()];
                        if (i11 == 1) {
                            baseContentItem.setInLibrary(true);
                            baseContentItem.setDownloaded(true);
                        } else if (i11 == 2 || i11 == 3) {
                            baseContentItem.setInLibrary(true);
                            baseContentItem.setDownloaded(false);
                        } else if (i11 == 4) {
                            baseContentItem.setInLibrary(false);
                            baseContentItem.setDownloaded(false);
                        } else if (i11 != 5) {
                            throw new C8537n();
                        }
                    }
                    C1355a.b bVar = new C1355a.b();
                    bVar.f4129e = z10;
                    bVar.f4125a = albumPageFragment.m15607y1().getIsShowOfflineContentOnly();
                    C1355a c1355a = new C1355a(bVar);
                    ActionSheetDialogFragment.C11604a c11604a = new ActionSheetDialogFragment.C11604a(collectionItemView);
                    c11604a.f41940b = false;
                    c11604a.f41941c = c1355a;
                    c11604a.f41945g = z10;
                    c11604a.f41943e = collectionItemView;
                    c11604a.f41947i = true;
                    ActionSheetDialogFragment actionSheetDialogFragmentM15886d1 = ActionSheetDialogFragment.m15886d1(c11604a);
                    actionSheetDialogFragmentM15886d1.f41929c = albumPageFragment.m15608z1();
                    actionSheetDialogFragmentM15886d1.show(albumPageFragment.requireActivity().m12337M(), "actionsheet");
                }
                return Unit.f64582a;
            case 2:
                ((InterfaceC25623t0) obj).setValue(Boolean.FALSE);
                SocialEditProfileFragment socialEditProfileFragment = (SocialEditProfileFragment) obj2;
                socialEditProfileFragment.f51405g = true;
                socialEditProfileFragment.dismissAllowingStateLoss();
                return Unit.f64582a;
            default:
                InterfaceC20458A interfaceC20458AInvoke = ((C18596b) obj2).f59945c.invoke();
                return ((InterfaceC19036h) obj).mo25088I(interfaceC20458AInvoke).m8829k(interfaceC20458AInvoke.mo26995I(0L));
        }
    }
}
