package p180I9;

import ai.C8541r;
import android.util.Log;
import bi.C10060L;
import com.apple.android.music.mediaapi.models.LibraryAlbum;
import com.apple.android.music.mediaapi.models.LibraryPlaylist;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd;
import com.apple.android.music.replayinapp.ReplayShareViewModel;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p102Ee.C1074f;
import p149Gj.C1732w;
import p280N6.C3918f;
import p280N6.InterfaceC3919g;
import p292Nj.C4060K;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: I9.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.medialibrary.playlistedit.impl.MediaApiPlaylistSessionImpl$fetchContainerMediaResponse$1", m24904f = "MediaApiPlaylistSessionImpl.kt", m24905l = {ReplayShareViewModel.SHARE_ASSET_WIDTH, 1118}, m24906m = "invokeSuspend")
public final class C2327i extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f7557a;

    /* JADX INFO: renamed from: b */
    public int f7558b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C2322d f7559c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ MediaEntity f7560d;

    /* JADX INFO: renamed from: I9.i$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC4866h {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C2322d f7561a;

        public a(C2322d c2322d) {
            this.f7561a = c2322d;
        }

        @Override // p355Qj.InterfaceC4866h
        public final Object emit(Object obj, Continuation continuation) throws Exception {
            MediaEntity[] data;
            MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
            C2322d c2322d = this.f7561a;
            String str = c2322d.f7479g;
            if (mediaApiResponse != null && (data = mediaApiResponse.getData()) != null) {
                new Integer(data.length);
            }
            if (mediaApiResponse == null) {
                C1074f.m1792b(c2322d.f7478f, "Error while fetching container", null, 14);
            } else if (mediaApiResponse.isCommandCompleted()) {
                c2322d.m3674W(mediaApiResponse, true);
            }
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2327i(C2322d c2322d, MediaEntity mediaEntity, Continuation<? super C2327i> continuation) {
        super(2, continuation);
        this.f7559c = c2322d;
        this.f7560d = mediaEntity;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C2327i(this.f7559c, this.f7560d, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C2327i) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x00a5, code lost:
    
        if (r14 == r0) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0183, code lost:
    
        if (r14.collect(r1, r13) == r0) goto L73;
     */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Exception {
        int i10;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = this.f7558b;
        MediaEntity mediaEntity = this.f7560d;
        C2322d c2322d = this.f7559c;
        if (i11 != 0) {
            if (i11 == 1) {
                i10 = this.f7557a;
                C8541r.m11034b(obj);
                if (!((Boolean) obj).booleanValue()) {
                    i10 = 0;
                }
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            String str = c2322d.f7479g;
            return Unit.f64582a;
        }
        C8541r.m11034b(obj);
        String str2 = c2322d.f7479g;
        int contentType = mediaEntity.getContentType();
        if (contentType == 1 || contentType == 2) {
            C2322d.m3659Q(c2322d);
            C4101g.m6221c(c2322d.f7487o, c2322d.f7482j, null, new C2340v(c2322d, mediaEntity, null, true, -1, null), 2);
        } else if (contentType == 3 || contentType == 4 || contentType == 5) {
            Long persistentId = mediaEntity.getPersistentId();
            long jLongValue = persistentId != null ? persistentId.longValue() : 0L;
            boolean z10 = (C1732w.m2980y(mediaEntity.getCloudId(), "0", false) || mediaEntity.getCloudId() == null) ? false : true;
            i10 = (jLongValue <= 0 || !z10) ? 0 : 1;
            if (mediaEntity instanceof LibraryPlaylist) {
                LibraryPlaylist libraryPlaylist = (LibraryPlaylist) mediaEntity;
                libraryPlaylist.getCloudId();
                if (z10 && libraryPlaylist.getPlaylistItems().length == 0) {
                    this.f7557a = i10;
                    this.f7558b = 1;
                    obj = C2322d.m3655L(c2322d, mediaEntity, this);
                }
                return enumC18475a;
            }
        } else {
            C4060K.m6151c(Log.e(c2322d.f7479g, "Content Type not supported " + mediaEntity.getContentType() + " "));
        }
        String str3 = c2322d.f7479g;
        return Unit.f64582a;
        MediaApiQueryCmd.Builder builderWithQueryResults = new MediaApiQueryCmd.Builder().forEntity(mediaEntity).withSources(i10 != 0 ? C10060L.m14334q(new Integer(2)) : C10060L.m14334q(new Integer(1), new Integer(2))).withMergeStrategy(C10060L.m14334q(new Integer(1), new Integer(2))).withQueryResults(i10 != 0);
        if (mediaEntity instanceof LibraryAlbum) {
            LibraryAlbum libraryAlbum = (LibraryAlbum) mediaEntity;
            LibraryAttributes libraryAttributes = libraryAlbum.getLibraryAttributes();
            AlbumLibraryAttributes albumLibraryAttributes = libraryAttributes instanceof AlbumLibraryAttributes ? (AlbumLibraryAttributes) libraryAttributes : null;
            Boolean boolValueOf = albumLibraryAttributes != null ? Boolean.valueOf(albumLibraryAttributes.getIsStrictLibraryInstance()) : null;
            String str4 = c2322d.f7479g;
            if (C19981l.m26521c(boolValueOf, Boolean.TRUE)) {
                C3918f.a aVar = new C3918f.a();
                aVar.m5995b(InterfaceC3919g.c.MediaTypeSong);
                aVar.m5995b(InterfaceC3919g.c.MediaTypeMusicVideo);
                aVar.f13347f = true;
                builderWithQueryResults.withMediaLibraryQueryParams(new C3918f(aVar));
            } else {
                libraryAlbum.setType(Relationship.ALBUMS_RELATIONSHIP_KEY);
                libraryAlbum.setId(albumLibraryAttributes != null ? albumLibraryAttributes.getStoreId() : null);
                builderWithQueryResults.withSources(C10060L.m14334q(new Integer(1), new Integer(2)));
            }
        }
        if (mediaEntity.getId() != null) {
            InterfaceC4864g<MediaApiResponse> interfaceC4864gQueryEntityWithFlow = MediaApiRepositoryHolder.INSTANCE.getInstance().queryEntityWithFlow(builderWithQueryResults.build());
            a aVar2 = new a(c2322d);
            this.f7558b = 2;
        }
        String str5 = c2322d.f7479g;
        return Unit.f64582a;
    }
}
