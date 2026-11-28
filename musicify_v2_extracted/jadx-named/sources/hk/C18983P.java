package hk;

import ai.AbstractC8525b;
import gi.AbstractC18773a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.util.LinkedHashMap;

/* JADX INFO: renamed from: hk.P */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC18777e(m24903c = "kotlinx.serialization.json.internal.JsonTreeReader", m24904f = "JsonTreeReader.kt", m24905l = {24}, m24906m = "readObject")
public final class C18983P extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public AbstractC8525b f60853a;

    /* JADX INFO: renamed from: b */
    public C18984Q f60854b;

    /* JADX INFO: renamed from: c */
    public LinkedHashMap f60855c;

    /* JADX INFO: renamed from: d */
    public String f60856d;

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f60857e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C18984Q f60858f;

    /* JADX INFO: renamed from: g */
    public int f60859g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18983P(C18984Q c18984q, AbstractC18773a abstractC18773a) {
        super(abstractC18773a);
        this.f60858f = c18984q;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f60857e = obj;
        this.f60859g |= Integer.MIN_VALUE;
        return C18984Q.m25180a(this.f60858f, null, this);
    }
}
