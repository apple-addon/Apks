package p031B9;

import ai.C8541r;
import com.apple.android.music.storeapi.model.responses.UserToken;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000A.C0001b;
import p067D1.C0767v;
import p292Nj.InterfaceC4052G;
import p326Pb.C4603e;
import p803oi.InterfaceC21237p;
import p994zb.C25790r;

/* JADX INFO: renamed from: B9.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.token.MediaApiTokenProviderImpl$getMusicUserToken$2", m24904f = "MediaApiTokenProviderImpl.kt", m24905l = {48, 48}, m24906m = "invokeSuspend")
public final class C0274e extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super String>, Object> {

    /* JADX INFO: renamed from: a */
    public String f955a;

    /* JADX INFO: renamed from: b */
    public int f956b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C0277h f957c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0274e(C0277h c0277h, Continuation<? super C0274e> continuation) {
        super(2, continuation);
        this.f957c = c0277h;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C0274e(this.f957c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super String> continuation) {
        return ((C0274e) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0077 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:41:0x0078 A[Catch: Exception -> 0x0015, TRY_LEAVE, TryCatch #2 {Exception -> 0x0015, blocks: (B:7:0x0010, B:38:0x0073, B:41:0x0078), top: B:52:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x0085 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:46:0x0086  */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        String musicUserToken;
        Object objMo524b;
        Exception e10;
        String music_token;
        UserToken userToken;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f956b;
        C0277h c0277h = this.f957c;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            musicUserToken = c0277h.f962a.getMusicUserToken();
            if ((musicUserToken != null && musicUserToken.length() > 0) || !C0001b.m7g()) {
                return musicUserToken;
            }
            try {
                C0767v.m1394e();
                this.f955a = musicUserToken;
                this.f956b = 1;
                objMo524b = c0277h.mo524b(this);
                if (objMo524b == enumC18475a) {
                }
                return enumC18475a;
            } catch (Exception e11) {
                String str = musicUserToken;
                e10 = e11;
                music_token = str;
                e10.getMessage();
                e10.printStackTrace();
            }
        } else if (i10 == 1) {
            String str2 = this.f955a;
            try {
                C8541r.m11034b(obj);
                objMo524b = obj;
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
            music_token = this.f955a;
            try {
                C8541r.m11034b(obj);
                userToken = (UserToken) obj;
                if (userToken == null) {
                    return music_token;
                }
                music_token = userToken.getMusic_token();
                if (music_token == null) {
                    return music_token;
                }
                c0277h.f962a.mo27153g(music_token);
                return music_token;
            } catch (Exception e13) {
                e10 = e13;
                e10.getMessage();
                e10.printStackTrace();
            }
        }
        String str3 = (String) objMo524b;
        if (str3 == null) {
            str3 = "";
        }
        this.f955a = musicUserToken;
        this.f956b = 2;
        Object objM6901b = C4603e.m6901b(new C25790r(str3, null), this);
        if (objM6901b != enumC18475a) {
            String str4 = musicUserToken;
            obj = objM6901b;
            music_token = str4;
            userToken = (UserToken) obj;
            if (userToken == null) {
                return music_token;
            }
            music_token = userToken.getMusic_token();
            if (music_token == null) {
                return music_token;
            }
            c0277h.f962a.mo27153g(music_token);
            return music_token;
        }
        return enumC18475a;
    }
}
