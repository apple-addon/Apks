package I9;

import Nj.G;
import Qj.InterfaceC1833h;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.replayinapp.ReplayShareViewModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.medialibrary.playlistedit.impl.MediaApiPlaylistSessionImpl$fetchContainerMediaResponse$1", f = "MediaApiPlaylistSessionImpl.kt", l = {ReplayShareViewModel.SHARE_ASSET_WIDTH, 1118}, m = "invokeSuspend")
public final class i extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f7478a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f7479b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f7480c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MediaEntity f7481d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ d f7482a;

        public a(d dVar) {
            this.f7482a = dVar;
        }

        @Override // Qj.InterfaceC1833h
        public final Object emit(Object obj, Continuation continuation) throws Exception {
            MediaEntity[] data;
            MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
            d dVar = this.f7482a;
            String str = dVar.f7402g;
            if (mediaApiResponse != null && (data = mediaApiResponse.getData()) != null) {
                new Integer(data.length);
            }
            if (mediaApiResponse == null) {
                Ee.f.b(dVar.f7401f, "Error while fetching container", null, 14);
            } else if (mediaApiResponse.isCommandCompleted()) {
                dVar.W(mediaApiResponse, true);
            }
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(d dVar, MediaEntity mediaEntity, Continuation<? super i> continuation) {
        super(2, continuation);
        this.f7480c = dVar;
        this.f7481d = mediaEntity;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new i(this.f7480c, this.f7481d, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((i) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x00a5, code lost:
    
        if (r14 == r0) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0183, code lost:
    
        if (r14.collect(r1, r13) == r0) goto L73;
     */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 414
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: I9.i.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
