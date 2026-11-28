package I9;

import Nj.G;
import androidx.lifecycle.MutableLiveData;
import com.apple.android.music.mediaapi.models.anthem.Edits;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.medialibrary.playlistedit.impl.MediaApiPlaylistSessionImpl$sendAnthemEvent$1", f = "MediaApiPlaylistSessionImpl.kt", l = {}, m = "invokeSuspend")
public final class w extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f7539a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ K9.b f7540b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List<G9.c> f7541c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List<Edits> f7542d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f7543e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f7544f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ K6.b f7545g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(d dVar, K9.b bVar, List<G9.c> list, List<Edits> list2, String str, String str2, K6.b bVar2, Continuation<? super w> continuation) {
        super(2, continuation);
        this.f7539a = dVar;
        this.f7540b = bVar;
        this.f7541c = list;
        this.f7542d = list2;
        this.f7543e = str;
        this.f7544f = str2;
        this.f7545g = bVar2;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new w(this.f7539a, this.f7540b, this.f7541c, this.f7542d, this.f7543e, this.f7544f, this.f7545g, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((w) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        p020ai.r.b(obj);
        MutableLiveData<com.apple.android.medialibrary.playlist.events.f> mutableLiveData = this.f7539a.f7400e;
        ArrayList arrayList = new ArrayList(this.f7542d);
        mutableLiveData.postValue(new G9.t(this.f7540b, this.f7541c, arrayList, this.f7543e, this.f7544f, this.f7545g));
        return Unit.f62964a;
    }
}
