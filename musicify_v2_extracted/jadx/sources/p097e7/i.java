package p097e7;

import com.apple.android.music.typeadapter.AppPermissionsTypeAdapter;
import com.apple.android.music.utils.C4141c;
import com.apple.mediaservices.amskit.fairplay.IExternalAppIntegrityProvider;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class i implements IExternalAppIntegrityProvider {

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.bootstrapper.amskit.GooglePlayIntegrityProvider", f = "GooglePlayIntegrityProvider.kt", l = {13}, m = "getAppIntegrityToken")
    public static final class a extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f57161a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f57163c;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f57161a = obj;
            this.f57163c |= Integer.MIN_VALUE;
            return i.this.getAppIntegrityToken(this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.apple.mediaservices.amskit.fairplay.IExternalAppIntegrityProvider
    public final Object getAppIntegrityToken(Continuation<? super IExternalAppIntegrityProvider.AppIntegrityData> continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f57163c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f57163c = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object objA = aVar.f57161a;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = aVar.f57163c;
        if (i11 == 0) {
            r.b(objA);
            C4141c c4141c = new C4141c();
            aVar.f57163c = 1;
            objA = c4141c.a(aVar);
            if (objA == aVar2) {
                return aVar2;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(objA);
        }
        String str = (String) objA;
        Oc.c.h().a();
        if (str == null) {
            return null;
        }
        return new IExternalAppIntegrityProvider.AppIntegrityData(str, AppPermissionsTypeAdapter.VOICE_SEARCH_APP);
    }
}
