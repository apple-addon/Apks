package p951xa;

import ai.C8541r;
import android.util.Log;
import androidx.lifecycle.MutableLiveData;
import bi.C10056H;
import bi.C10075n;
import com.apple.android.music.common.C11590T0;
import com.apple.android.music.common.EnumC11592U0;
import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.repository.MediaApiRepository;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19960B;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19981l;
import p118F9.C1358d;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: xa.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.room.datasource.PathRoomPositionalDataSource$loadInternal$2", m24904f = "PathRoomPositionalDataSource.kt", m24905l = {189}, m24906m = "invokeSuspend")
public final class C25079d extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Object>, Object> {

    /* JADX INFO: renamed from: a */
    public int f85566a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f85567b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ boolean f85568c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C25077b f85569d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Integer f85570e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Integer f85571f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ boolean f85572g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C19964F<List<MediaEntity>> f85573h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C25079d(String str, boolean z10, C25077b c25077b, Integer num, Integer num2, boolean z11, C19964F<List<MediaEntity>> c19964f, Continuation<? super C25079d> continuation) {
        super(2, continuation);
        this.f85567b = str;
        this.f85568c = z10;
        this.f85569d = c25077b;
        this.f85570e = num;
        this.f85571f = num2;
        this.f85572g = z11;
        this.f85573h = c19964f;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C19964F<List<MediaEntity>> c19964f = this.f85573h;
        return new C25079d(this.f85567b, this.f85568c, this.f85569d, this.f85570e, this.f85571f, this.f85572g, c19964f, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Object> continuation) {
        return ((C25079d) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00aa  */
    /* JADX WARN: Type inference failed for: r1v15, types: [T, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v28, types: [T, java.util.ArrayList] */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) throws Exception {
        Map<String, String> mapM2285a;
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
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f85566a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            MediaApiQueryCmd.Builder builder = new MediaApiQueryCmd.Builder();
            builder.withGroup(MediaApiRepository.GroupType.FROM_PATH, this.f85567b);
            if (this.f85568c) {
                mapM2285a = C1358d.m2285a("platform", "android");
            } else {
                C25077b c25077b = this.f85569d;
                Map<String, String> map = c25077b.f85547d;
                Integer num = this.f85570e;
                Integer num2 = this.f85571f;
                LinkedHashMap linkedHashMapM14321B = C10056H.m14321B(map);
                if (num != null) {
                    linkedHashMapM14321B.put("offset", num.toString());
                }
                if (c25077b.f85550g) {
                    linkedHashMapM14321B.put("limit[contents]", num2.toString());
                } else {
                    linkedHashMapM14321B.put("limit", num2.toString());
                }
                c25077b.f85547d = linkedHashMapM14321B;
                mapM2285a = this.f85569d.f85547d;
            }
            MediaApiRepository companion = MediaApiRepositoryHolder.INSTANCE.getInstance();
            MediaApiQueryCmd mediaApiQueryCmdBuild = builder.build();
            this.f85566a = 1;
            obj = companion.getGroupResponse(mediaApiQueryCmdBuild, mapM2285a, this);
            if (obj == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
        C25077b c25077b2 = this.f85569d;
        if (this.f85568c || !c25077b2.f85550g) {
            if (mediaApiResponse != null) {
                next = mediaApiResponse.getNext();
            } else {
                next = null;
            }
        } else if (mediaApiResponse == null || (data3 = mediaApiResponse.getData()) == null || (mediaEntity2 = (MediaEntity) C10075n.m14359S(data3)) == null || (relationships2 = mediaEntity2.getRelationships()) == null || (relationship2 = relationships2.get("contents")) == null) {
            next = null;
        } else {
            next = relationship2.getNext();
        }
        c25077b2.f85552i = next;
        C19960B c19960b = new C19960B();
        if (this.f85568c || (this.f85569d.f85547d.containsKey("omit[resource]") && !this.f85569d.f85550g)) {
            if (mediaApiResponse != null && (data = mediaApiResponse.getData()) != null) {
                C19964F<List<MediaEntity>> c19964f = this.f85573h;
                c19960b.f64583a = true;
                c19964f.f64587a = C10075n.m14382p0(data);
            }
        } else if (mediaApiResponse != null && (data2 = mediaApiResponse.getData()) != null && (mediaEntity = (MediaEntity) C10075n.m14359S(data2)) != null && (relationships = mediaEntity.getRelationships()) != null && (relationship = relationships.get("contents")) != null && (entities = relationship.getEntities()) != null) {
            C19964F<List<MediaEntity>> c19964f2 = this.f85573h;
            c19960b.f64583a = true;
            c19964f2.f64587a = C10075n.m14382p0(entities);
        }
        if (c19960b.f64583a) {
            this.f85569d.f85548e.postValue(new C11590T0<>(EnumC11592U0.SUCCESS, null, null));
            return Unit.f64582a;
        }
        Error error = (mediaApiResponse == null || (errors = mediaApiResponse.getErrors()) == null) ? null : (Error) C10075n.m14359S(errors);
        if (C19981l.m26521c(error != null ? error.getCode() : null, Error.CODE_NO_RELATED_RESOURCES)) {
            return new Integer(Log.i("b", "loadInternal(): End of data pagination reached for ".concat(this.f85567b)));
        }
        Exception exc = new Exception("Unable to find array of entities in the response. Error: " + error);
        exc.getMessage();
        if (!this.f85572g) {
            throw exc;
        }
        MutableLiveData<C11590T0<Unit>> mutableLiveData = this.f85569d.f85548e;
        EnumC11592U0 enumC11592U0 = EnumC11592U0.FAIL;
        Unit unit = Unit.f64582a;
        mutableLiveData.postValue(new C11590T0<>(enumC11592U0, unit, exc));
        return unit;
    }
}
