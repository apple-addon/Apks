package p255M2;

import android.content.Context;
import android.content.SharedPreferences;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: M2.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3595a extends AbstractC19983n implements InterfaceC21222a<SharedPreferences> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f12104a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f12105b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3595a(Context context, String str) {
        super(0);
        this.f12104a = context;
        this.f12105b = str;
    }

    @Override // p803oi.InterfaceC21222a
    public final SharedPreferences invoke() {
        SharedPreferences sharedPreferences = this.f12104a.getSharedPreferences(this.f12105b, 0);
        C19981l.m26524f(sharedPreferences, "context.getSharedPrefere…me, Context.MODE_PRIVATE)");
        return sharedPreferences;
    }
}
