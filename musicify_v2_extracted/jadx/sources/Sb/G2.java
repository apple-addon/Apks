package Sb;

import android.content.Context;
import com.apple.android.music.collection2.fragment.AlbumPageFragment;
import com.apple.android.music.common.actionsheet.ActionSheetDialogFragment;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.Album;
import com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.social.fragments.SocialEditProfileFragment;
import kotlin.Unit;
import p132g0.C4984b;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class G2 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19505a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f19506b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f19507c;

    public /* synthetic */ G2(Object obj, int i10, Object obj2) {
        this.f19505a = i10;
        this.f19506b = obj;
        this.f19507c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.a
    public final Object invoke() {
        Object obj = this.f19507c;
        Object obj2 = this.f19506b;
        switch (this.f19505a) {
            case 0:
                ((p308oi.l) obj2).invoke((A7.b) obj);
                return Unit.f62964a;
            case 1:
                int i10 = AlbumPageFragment.f39671k;
                Album album = (Album) ((InterfaceC7000t0) obj).getValue();
                AlbumPageFragment albumPageFragment = (AlbumPageFragment) obj2;
                if (album != null) {
                    Context context = albumPageFragment.getContext();
                    if (context != null) {
                        com.apple.android.music.metrics.b.v(context, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.ACTION_SHEET, album.getId(), null);
                    }
                    boolean z10 = albumPageFragment.y1().getLaunchMode() == 1;
                    LibraryAttributes libraryAttributes = album.getLibraryAttributes();
                    AlbumLibraryAttributes albumLibraryAttributes = libraryAttributes instanceof AlbumLibraryAttributes ? (AlbumLibraryAttributes) libraryAttributes : null;
                    if (albumLibraryAttributes != null) {
                        albumLibraryAttributes.setStrictLibraryInstance(z10);
                    }
                    CollectionItemView collectionItemView = album.toCollectionItemView(null, false);
                    BaseContentItem baseContentItem = collectionItemView instanceof BaseContentItem ? (BaseContentItem) collectionItemView : null;
                    if (baseContentItem != null) {
                        int i11 = AlbumPageFragment.k.f39734b[albumPageFragment.y1().getActionButtonState().getValue().f39611a.ordinal()];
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
                            throw new p020ai.n();
                        }
                    }
                    F9.a.b bVar = new F9.a.b();
                    bVar.f4114e = z10;
                    bVar.f4110a = albumPageFragment.y1().getIsShowOfflineContentOnly();
                    F9.a aVar = new F9.a(bVar);
                    ActionSheetDialogFragment.a aVar2 = new ActionSheetDialogFragment.a(collectionItemView);
                    aVar2.f40750b = false;
                    aVar2.f40751c = aVar;
                    aVar2.f40755g = z10;
                    aVar2.f40753e = collectionItemView;
                    aVar2.f40757i = true;
                    ActionSheetDialogFragment actionSheetDialogFragmentD1 = ActionSheetDialogFragment.d1(aVar2);
                    actionSheetDialogFragmentD1.f40740c = albumPageFragment.z1();
                    actionSheetDialogFragmentD1.show(albumPageFragment.requireActivity().M(), "actionsheet");
                }
                return Unit.f62964a;
            case 2:
                ((InterfaceC7000t0) obj).setValue(Boolean.FALSE);
                SocialEditProfileFragment socialEditProfileFragment = (SocialEditProfileFragment) obj2;
                socialEditProfileFragment.f50034g = true;
                socialEditProfileFragment.dismissAllowingStateLoss();
                return Unit.f62964a;
            default:
                p252m1.A aInvoke = ((C4984b) obj2).f58394c.invoke();
                return ((p172i0.h) obj).I(aInvoke).k(aInvoke.I(0L));
        }
    }
}
