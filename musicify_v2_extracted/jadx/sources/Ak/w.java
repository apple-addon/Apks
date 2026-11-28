package Ak;

import android.annotation.TargetApi;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Optional;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@TargetApi(24)
@IgnoreJRERequirement
public final class w extends InterfaceC0954h.a {

    /* JADX INFO: compiled from: MusicApp */
    @IgnoreJRERequirement
    public static final class a<T> implements InterfaceC0954h<jk.F, Optional<T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final InterfaceC0954h<jk.F, T> f708a;

        public a(InterfaceC0954h<jk.F, T> interfaceC0954h) {
            this.f708a = interfaceC0954h;
        }

        @Override // Ak.InterfaceC0954h
        public final Object convert(jk.F f10) throws IOException {
            return Optional.ofNullable(this.f708a.convert(f10));
        }
    }

    @Override // Ak.InterfaceC0954h.a
    public final InterfaceC0954h<jk.F, ?> b(Type type, Annotation[] annotationArr, G g10) {
        if (K.e(type) != Optional.class) {
            return null;
        }
        return new a(g10.c(K.d(0, (ParameterizedType) type), annotationArr));
    }
}
