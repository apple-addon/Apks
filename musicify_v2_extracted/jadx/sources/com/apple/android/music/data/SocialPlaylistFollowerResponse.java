package com.apple.android.music.data;

import com.apple.android.music.model.BaseStorePlatformResponse;
import com.apple.android.music.model.CollectionItemView;
import ek.b;
import fk.C4962e;
import fk.k0;
import fk.o0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.C5263g;
import p042bi.v;
import p042bi.x;
import p044bk.c;
import p044bk.h;
import p088dk.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000  2\u00020\u0001:\u0002! B\u0007¢\u0006\u0004\b\u0002\u0010\u0003B+\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0002\u0010\u000bJ'\u0010\u0014\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0019\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR(\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\b\u0010\u001d\u0012\u0004\b\u001f\u0010\u0003\u001a\u0004\b\u001e\u0010\u0016¨\u0006\""}, d2 = {"Lcom/apple/android/music/data/SocialPlaylistFollowerResponse;", "Lcom/apple/android/music/model/BaseStorePlatformResponse;", "<init>", "()V", "", "seen0", "", "", "ids", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/util/List;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$app_fuseRelease", "(Lcom/apple/android/music/data/SocialPlaylistFollowerResponse;Lek/b;Ldk/e;)V", "write$Self", "getItemIds", "()Ljava/util/List;", "getItemCount", "()I", "index", "Lcom/apple/android/music/model/CollectionItemView;", "getItemAtIndex", "(I)Lcom/apple/android/music/model/CollectionItemView;", "Ljava/util/List;", "getIds", "getIds$annotations", "Companion", "$serializer", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@h
public final class SocialPlaylistFollowerResponse extends BaseStorePlatformResponse {
    private final List<String> ids;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final c<Object>[] $childSerializers = {new C4962e(o0.f58340a)};

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/data/SocialPlaylistFollowerResponse$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/data/SocialPlaylistFollowerResponse;", "serializer", "()Lbk/c;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final c<SocialPlaylistFollowerResponse> serializer() {
            return SocialPlaylistFollowerResponse$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C5263g c5263g) {
            this();
        }
    }

    public /* synthetic */ SocialPlaylistFollowerResponse(int i10, List list, k0 k0Var) {
        if ((i10 & 1) == 0) {
            this.ids = null;
        } else {
            this.ids = list;
        }
    }

    public static final /* synthetic */ void write$Self$app_fuseRelease(SocialPlaylistFollowerResponse self, b output, e serialDesc) {
        c<Object>[] cVarArr = $childSerializers;
        if (!output.u0(serialDesc) && self.ids == null) {
            return;
        }
        output.Z(serialDesc, 0, cVarArr[0], self.ids);
    }

    public final List<String> getIds() {
        return this.ids;
    }

    @Override // Z6.c, Z6.f
    public CollectionItemView getItemAtIndex(int index) {
        String str;
        List<String> list = this.ids;
        if (list == null || (str = (String) v.e0(index, list)) == null) {
            return null;
        }
        return getStorePlatformData().get(str);
    }

    @Override // Z6.c, Z6.f
    public int getItemCount() {
        List<String> list = this.ids;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public SocialPlaylistFollowerResponse() {
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public List<String> getItemIds() {
        List<String> list = this.ids;
        return list == null ? x.f36258a : list;
    }

    public static /* synthetic */ void getIds$annotations() {
    }
}
