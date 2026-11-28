package p180I9;

import ai.C8541r;
import androidx.lifecycle.MutableLiveData;
import com.apple.android.medialibrary.playlist.events.C10512f;
import com.apple.android.music.mediaapi.models.anthem.Edits;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p139G9.C1608c;
import p139G9.C1625t;
import p219K6.C3241b;
import p222K9.EnumC3245b;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: I9.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.medialibrary.playlistedit.impl.MediaApiPlaylistSessionImpl$sendAnthemEvent$1", m24904f = "MediaApiPlaylistSessionImpl.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C2341w extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2322d f7619a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ EnumC3245b f7620b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ List<C1608c> f7621c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ List<Edits> f7622d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ String f7623e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ String f7624f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C3241b f7625g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2341w(C2322d c2322d, EnumC3245b enumC3245b, List<C1608c> list, List<Edits> list2, String str, String str2, C3241b c3241b, Continuation<? super C2341w> continuation) {
        super(2, continuation);
        this.f7619a = c2322d;
        this.f7620b = enumC3245b;
        this.f7621c = list;
        this.f7622d = list2;
        this.f7623e = str;
        this.f7624f = str2;
        this.f7625g = c3241b;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C2341w(this.f7619a, this.f7620b, this.f7621c, this.f7622d, this.f7623e, this.f7624f, this.f7625g, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C2341w) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        MutableLiveData<C10512f> mutableLiveData = this.f7619a.f7477e;
        ArrayList arrayList = new ArrayList(this.f7622d);
        mutableLiveData.postValue(new C1625t(this.f7620b, this.f7621c, arrayList, this.f7623e, this.f7624f, this.f7625g));
        return Unit.f64582a;
    }
}
