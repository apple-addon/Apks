package Ni;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class E implements D {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f13488b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f13489c;

    public E() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
        this.f13488b = byteArrayOutputStream;
        this.f13489c = new DataOutputStream(byteArrayOutputStream);
    }

    public E(Map map) {
        this.f13488b = map;
        this.f13489c = new p408tj.c("Java nullability annotation states").f(new Di.r(this, 1));
    }
}
