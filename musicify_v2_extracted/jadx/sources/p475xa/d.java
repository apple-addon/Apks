package p475xa;

import Nj.G;
import android.util.Log;
import androidx.lifecycle.MutableLiveData;
import com.apple.android.music.common.T0;
import com.apple.android.music.common.U0;
import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.repository.MediaApiRepository;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.B;
import kotlin.jvm.internal.F;
import kotlin.jvm.internal.l;
import p020ai.r;
import p042bi.H;
import p042bi.n;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.room.datasource.PathRoomPositionalDataSource$loadInternal$2", f = "PathRoomPositionalDataSource.kt", l = {189}, m = "invokeSuspend")
public final class d extends i implements p<G, Continuation<? super Object>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f83712a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f83713b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f83714c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f83715d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Integer f83716e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Integer f83717f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f83718g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ F<List<MediaEntity>> f83719h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(String str, boolean z10, b bVar, Integer num, Integer num2, boolean z11, F<List<MediaEntity>> f10, Continuation<? super d> continuation) {
        super(2, continuation);
        this.f83713b = str;
        this.f83714c = z10;
        this.f83715d = bVar;
        this.f83716e = num;
        this.f83717f = num2;
        this.f83718g = z11;
        this.f83719h = f10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        F<List<MediaEntity>> f10 = this.f83719h;
        return new d(this.f83713b, this.f83714c, this.f83715d, this.f83716e, this.f83717f, this.f83718g, f10, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Object> continuation) {
        return ((d) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00aa  */
    /* JADX WARN: Type inference failed for: r1v15, types: [T, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v28, types: [T, java.util.ArrayList] */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) throws Exception {
        Map<String, String> mapA;
        String next;
        MediaEntity[] data;
        Error[] errors;
        MediaEntity[] data2;
        MediaEntity mediaEntity;
        Map<String, Relationship> relationships;
        Relationship relationship;
        MediaEntity[] entities;
        MediaEntity[] data3;
        MediaEntity mediaEntity2;
        Map<String, Relationship> relationships2;
        Relationship relationship2;
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.f83712a;
        if (i10 == 0) {
            r.b(obj);
            MediaApiQueryCmd.Builder builder = new MediaApiQueryCmd.Builder();
            builder.withGroup(MediaApiRepository.GroupType.FROM_PATH, this.f83713b);
            if (this.f83714c) {
                mapA = F9.d.a("platform", "android");
            } else {
                b bVar = this.f83715d;
                Map<String, String> map = bVar.f83693d;
                Integer num = this.f83716e;
                Integer num2 = this.f83717f;
                LinkedHashMap linkedHashMapB = H.B(map);
                if (num != null) {
                    linkedHashMapB.put("offset", num.toString());
                }
                if (bVar.f83696g) {
                    linkedHashMapB.put("limit[contents]", num2.toString());
                } else {
                    linkedHashMapB.put("limit", num2.toString());
                }
                bVar.f83693d = linkedHashMapB;
                mapA = this.f83715d.f83693d;
            }
            MediaApiRepository companion = MediaApiRepositoryHolder.INSTANCE.getInstance();
            MediaApiQueryCmd mediaApiQueryCmdBuild = builder.build();
            this.f83712a = 1;
            obj = companion.getGroupResponse(mediaApiQueryCmdBuild, mapA, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
        }
        MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
        b bVar2 = this.f83715d;
        if (this.f83714c || !bVar2.f83696g) {
            if (mediaApiResponse != null) {
                next = mediaApiResponse.getNext();
            } else {
                next = null;
            }
        } else if (mediaApiResponse == null || (data3 = mediaApiResponse.getData()) == null || (mediaEntity2 = (MediaEntity) n.S(data3)) == null || (relationships2 = mediaEntity2.getRelationships()) == null || (relationship2 = relationships2.get("contents")) == null) {
            next = null;
        } else {
            next = relationship2.getNext();
        }
        bVar2.f83698i = next;
        B b10 = new B();
        if (this.f83714c || (this.f83715d.f83693d.containsKey("omit[resource]") && !this.f83715d.f83696g)) {
            if (mediaApiResponse != null && (data = mediaApiResponse.getData()) != null) {
                F<List<MediaEntity>> f10 = this.f83719h;
                b10.f62965a = true;
                f10.f62969a = n.p0(data);
            }
        } else if (mediaApiResponse != null && (data2 = mediaApiResponse.getData()) != null && (mediaEntity = (MediaEntity) n.S(data2)) != null && (relationships = mediaEntity.getRelationships()) != null && (relationship = relationships.get("contents")) != null && (entities = relationship.getEntities()) != null) {
            F<List<MediaEntity>> f11 = this.f83719h;
            b10.f62965a = true;
            f11.f62969a = n.p0(entities);
        }
        if (b10.f62965a) {
            this.f83715d.f83694e.postValue(new T0<>(U0.SUCCESS, null, null));
            return Unit.f62964a;
        }
        Error error = (mediaApiResponse == null || (errors = mediaApiResponse.getErrors()) == null) ? null : (Error) n.S(errors);
        if (l.c(error != null ? error.getCode() : null, Error.CODE_NO_RELATED_RESOURCES)) {
            return new Integer(Log.i("b", "loadInternal(): End of data pagination reached for ".concat(this.f83713b)));
        }
        Exception exc = new Exception("Unable to find array of entities in the response. Error: " + error);
        exc.getMessage();
        if (!this.f83718g) {
            throw exc;
        }
        MutableLiveData<T0<Unit>> mutableLiveData = this.f83715d.f83694e;
        U0 u9 = U0.FAIL;
        Unit unit = Unit.f62964a;
        mutableLiveData.postValue(new T0<>(u9, unit, exc));
        return unit;
    }
}
