package p617e7;

import ai.C8541r;
import com.apple.android.music.typeadapter.AppPermissionsTypeAdapter;
import com.apple.android.music.utils.C15546c;
import com.apple.mediaservices.amskit.fairplay.IExternalAppIntegrityProvider;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.coroutines.Continuation;
import p306Oc.C4446c;

/* JADX INFO: renamed from: e7.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C18253i implements IExternalAppIntegrityProvider {

    /* JADX INFO: renamed from: e7.i$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.bootstrapper.amskit.GooglePlayIntegrityProvider", m24904f = "GooglePlayIntegrityProvider.kt", m24905l = {13}, m24906m = "getAppIntegrityToken")
    public static final class a extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f58676a;

        /* JADX INFO: renamed from: c */
        public int f58678c;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f58676a = obj;
            this.f58678c |= Integer.MIN_VALUE;
            return C18253i.this.getAppIntegrityToken(this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.apple.mediaservices.amskit.fairplay.IExternalAppIntegrityProvider
    public final Object getAppIntegrityToken(Continuation<? super IExternalAppIntegrityProvider.AppIntegrityData> continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f58678c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f58678c = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object objM19390a = aVar.f58676a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = aVar.f58678c;
        if (i11 == 0) {
            C8541r.m11034b(objM19390a);
            C15546c c15546c = new C15546c();
            aVar.f58678c = 1;
            objM19390a = c15546c.m19390a(aVar);
            if (objM19390a == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objM19390a);
        }
        String str = (String) objM19390a;
        C4446c.m6770h().m26776a();
        if (str == null) {
            return null;
        }
        return new IExternalAppIntegrityProvider.AppIntegrityData(str, AppPermissionsTypeAdapter.VOICE_SEARCH_APP);
    }
}
