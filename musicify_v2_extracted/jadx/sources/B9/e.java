package B9;

import D1.v;
import Nj.G;
import com.apple.android.music.storeapi.model.responses.UserToken;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.mediaapi.token.MediaApiTokenProviderImpl$getMusicUserToken$2", f = "MediaApiTokenProviderImpl.kt", l = {48, 48}, m = "invokeSuspend")
public final class e extends i implements p<G, Continuation<? super String>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f973a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f974b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h f975c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(h hVar, Continuation<? super e> continuation) {
        super(2, continuation);
        this.f975c = hVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new e(this.f975c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super String> continuation) {
        return ((e) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0077 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:41:0x0078 A[Catch: Exception -> 0x0015, TRY_LEAVE, TryCatch #2 {Exception -> 0x0015, blocks: (B:7:0x0010, B:38:0x0073, B:41:0x0078), top: B:52:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x0085 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:46:0x0086  */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        String musicUserToken;
        Object objB;
        Exception e10;
        String music_token;
        UserToken userToken;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f974b;
        h hVar = this.f975c;
        if (i10 == 0) {
            r.b(obj);
            musicUserToken = hVar.f980a.getMusicUserToken();
            if ((musicUserToken != null && musicUserToken.length() > 0) || !A.b.g()) {
                return musicUserToken;
            }
            try {
                v.e();
                this.f973a = musicUserToken;
                this.f974b = 1;
                objB = hVar.b(this);
                if (objB == aVar) {
                }
                return aVar;
            } catch (Exception e11) {
                String str = musicUserToken;
                e10 = e11;
                music_token = str;
                e10.getMessage();
                e10.printStackTrace();
            }
        } else if (i10 == 1) {
            String str2 = this.f973a;
            try {
                r.b(obj);
                objB = obj;
                musicUserToken = str2;
            } catch (Exception e12) {
                e10 = e12;
                music_token = str2;
                e10.getMessage();
                e10.printStackTrace();
            }
        } else {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            music_token = this.f973a;
            try {
                r.b(obj);
                userToken = (UserToken) obj;
                if (userToken == null) {
                    return music_token;
                }
                music_token = userToken.getMusic_token();
                if (music_token == null) {
                    return music_token;
                }
                hVar.f980a.g(music_token);
                return music_token;
            } catch (Exception e13) {
                e10 = e13;
                e10.getMessage();
                e10.printStackTrace();
            }
        }
        String str3 = (String) objB;
        if (str3 == null) {
            str3 = "";
        }
        this.f973a = musicUserToken;
        this.f974b = 2;
        Object objB2 = Pb.e.b(new p516zb.r(str3, null), this);
        if (objB2 != aVar) {
            String str4 = musicUserToken;
            obj = objB2;
            music_token = str4;
            userToken = (UserToken) obj;
            if (userToken == null) {
                return music_token;
            }
            music_token = userToken.getMusic_token();
            if (music_token == null) {
                return music_token;
            }
            hVar.f980a.g(music_token);
            return music_token;
        }
        return aVar;
    }
}
