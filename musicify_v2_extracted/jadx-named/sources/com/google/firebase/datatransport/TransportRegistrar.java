package com.google.firebase.datatransport;

import android.content.Context;
import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import p101Ed.InterfaceC1067i;
import p118F9.C1361g;
import p118F9.C1362h;
import p118F9.C1363i;
import p122Fd.C1414a;
import p146Gg.InterfaceC1699a;
import p146Gg.InterfaceC1700b;
import p163Hd.C1962y;
import p493Xg.C7843f;
import pg.C21639a;
import pg.C21649k;
import pg.C21659u;
import pg.InterfaceC21640b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@Keep
public class TransportRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-transport";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ InterfaceC1067i lambda$getComponents$0(InterfaceC21640b interfaceC21640b) {
        C1962y.m3270b((Context) interfaceC21640b.mo28302a(Context.class));
        return C1962y.m3269a().m3271c(C1414a.f4396f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ InterfaceC1067i lambda$getComponents$1(InterfaceC21640b interfaceC21640b) {
        C1962y.m3270b((Context) interfaceC21640b.mo28302a(Context.class));
        return C1962y.m3269a().m3271c(C1414a.f4396f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ InterfaceC1067i lambda$getComponents$2(InterfaceC21640b interfaceC21640b) {
        C1962y.m3270b((Context) interfaceC21640b.mo28302a(Context.class));
        return C1962y.m3269a().m3271c(C1414a.f4395e);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<C21639a<?>> getComponents() {
        C21639a.a aVarM28296a = C21639a.m28296a(InterfaceC1067i.class);
        aVarM28296a.f70253a = LIBRARY_NAME;
        aVarM28296a.m28299a(C21649k.m28314a(Context.class));
        aVarM28296a.f70258f = new C1361g(1);
        C21639a c21639aM28300b = aVarM28296a.m28300b();
        C21639a.a aVarM28297b = C21639a.m28297b(new C21659u(InterfaceC1699a.class, InterfaceC1067i.class));
        aVarM28297b.m28299a(C21649k.m28314a(Context.class));
        aVarM28297b.f70258f = new C1362h(1);
        C21639a c21639aM28300b2 = aVarM28297b.m28300b();
        C21639a.a aVarM28297b2 = C21639a.m28297b(new C21659u(InterfaceC1700b.class, InterfaceC1067i.class));
        aVarM28297b2.m28299a(C21649k.m28314a(Context.class));
        aVarM28297b2.f70258f = new C1363i();
        return Arrays.asList(c21639aM28300b, c21639aM28300b2, aVarM28297b2.m28300b(), C7843f.m10284a(LIBRARY_NAME, "19.0.0"));
    }
}
