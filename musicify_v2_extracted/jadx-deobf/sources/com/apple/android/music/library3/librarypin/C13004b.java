package com.apple.android.music.library3.librarypin;

import android.content.Context;
import bi.C10056H;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.library.model.LibraryState;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.player.C13606L0;
import com.apple.android.music.social.fragments.onboarding.FollowFriendsStepFragment;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p118F9.C1355a;
import p803oi.InterfaceC21222a;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.android.music.library3.librarypin.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C13004b implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f45903a = 1;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Context f45904b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC21222a f45905c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f45906d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f45907e;

    public /* synthetic */ C13004b(FollowFriendsStepFragment followFriendsStepFragment, Context context, InterfaceC21222a interfaceC21222a, InterfaceC25623t0 interfaceC25623t0) {
        this.f45906d = followFriendsStepFragment;
        this.f45904b = context;
        this.f45905c = interfaceC21222a;
        this.f45907e = interfaceC25623t0;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        Object obj = this.f45907e;
        InterfaceC21222a interfaceC21222a = this.f45905c;
        Object obj2 = this.f45906d;
        switch (this.f45903a) {
            case 0:
                interfaceC21222a.invoke();
                MediaEntity mediaEntity = (MediaEntity) obj2;
                C19981l.m26525g(mediaEntity, "mediaEntity");
                Context context = this.f45904b;
                C19981l.m26525g(context, "context");
                CollectionItemView collectionItemView = mediaEntity.toCollectionItemView(null);
                LibraryState libraryState = (LibraryState) obj;
                if (mediaEntity.getContentType() == 6) {
                    LibraryPinKt.m16718h(collectionItemView, true, context, libraryState);
                } else {
                    C1355a c1355aM16713c = LibraryPinKt.m16713c(libraryState);
                    float f10 = C13014l.f45942a;
                    C13606L0.m17216K(collectionItemView, c1355aM16713c, context, false, "library / pins");
                }
                break;
            default:
                FollowFriendsStepFragment followFriendsStepFragment = (FollowFriendsStepFragment) obj2;
                if (followFriendsStepFragment.m19148i1()) {
                    EnumC13331b.m16921t(this.f45904b, ClickEvent.ClickTargetType.GridItemButton, ClickEvent.ClickActionType.NAVIGATE, null, null, null, C10056H.m14323r(new Pair("title", "Done")));
                    interfaceC21222a.invoke();
                } else {
                    FollowFriendsStepFragment.m19146g1((InterfaceC25623t0) obj, true);
                    followFriendsStepFragment.m19147h1().fetchUserProfile(true);
                }
                break;
        }
        return Unit.f64582a;
    }

    public /* synthetic */ C13004b(InterfaceC21222a interfaceC21222a, MediaEntity mediaEntity, Context context, LibraryState libraryState) {
        this.f45905c = interfaceC21222a;
        this.f45906d = mediaEntity;
        this.f45904b = context;
        this.f45907e = libraryState;
    }
}
