package com.apple.android.music.library3.librarypin;

import android.content.Context;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.library.model.LibraryState;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.player.L0;
import com.apple.android.music.social.fragments.onboarding.FollowFriendsStepFragment;
import kotlin.Pair;
import kotlin.Unit;
import p042bi.H;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44672a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f44673b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p308oi.a f44674c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f44675d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f44676e;

    public /* synthetic */ b(FollowFriendsStepFragment followFriendsStepFragment, Context context, p308oi.a aVar, InterfaceC7000t0 interfaceC7000t0) {
        this.f44675d = followFriendsStepFragment;
        this.f44673b = context;
        this.f44674c = aVar;
        this.f44676e = interfaceC7000t0;
    }

    @Override // p308oi.a
    public final Object invoke() {
        Object obj = this.f44676e;
        p308oi.a aVar = this.f44674c;
        Object obj2 = this.f44675d;
        switch (this.f44672a) {
            case 0:
                aVar.invoke();
                MediaEntity mediaEntity = (MediaEntity) obj2;
                kotlin.jvm.internal.l.g(mediaEntity, "mediaEntity");
                Context context = this.f44673b;
                kotlin.jvm.internal.l.g(context, "context");
                CollectionItemView collectionItemView = mediaEntity.toCollectionItemView(null);
                LibraryState libraryState = (LibraryState) obj;
                if (mediaEntity.getContentType() == 6) {
                    LibraryPinKt.h(collectionItemView, true, context, libraryState);
                } else {
                    F9.a aVarC = LibraryPinKt.c(libraryState);
                    float f10 = l.f44711a;
                    L0.K(collectionItemView, aVarC, context, false, "library / pins");
                }
                break;
            default:
                FollowFriendsStepFragment followFriendsStepFragment = (FollowFriendsStepFragment) obj2;
                if (followFriendsStepFragment.i1()) {
                    com.apple.android.music.metrics.b.t(this.f44673b, ClickEvent.ClickTargetType.GridItemButton, ClickEvent.ClickActionType.NAVIGATE, null, null, null, H.r(new Pair("title", "Done")));
                    aVar.invoke();
                } else {
                    FollowFriendsStepFragment.g1((InterfaceC7000t0) obj, true);
                    followFriendsStepFragment.h1().fetchUserProfile(true);
                }
                break;
        }
        return Unit.f62964a;
    }

    public /* synthetic */ b(p308oi.a aVar, MediaEntity mediaEntity, Context context, LibraryState libraryState) {
        this.f44674c = aVar;
        this.f44675d = mediaEntity;
        this.f44673b = context;
        this.f44676e = libraryState;
    }
}
