package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4573c extends AbstractC4643m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f53696c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4573c(String str, int i10) {
        super(str);
        this.f53696c = i10;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4643m
    public final InterfaceC4671q a(C4646m2 c4646m2, List list) {
        switch (this.f53696c) {
            case 0:
                return new C4622j(Double.valueOf(0.0d));
            default:
                return this;
        }
    }
}
