package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.g3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4605g3 implements D4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC4591e3.a f53754a;

    public C4605g3(AbstractC4591e3.a aVar) {
        Charset charset = C4709v3.f53901a;
        if (aVar == null) {
            throw new NullPointerException("output");
        }
        this.f53754a = aVar;
        aVar.f53724b = this;
    }

    public final void a(int i10, Object obj, InterfaceC4599f4 interfaceC4599f4) throws IOException {
        AbstractC4591e3.a aVar = this.f53754a;
        aVar.F1(i10, 3);
        interfaceC4599f4.f((T3) obj, aVar.f53724b);
        aVar.F1(i10, 4);
    }
}
