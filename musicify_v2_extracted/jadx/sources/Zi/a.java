package Zi;

import java.io.DataInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.jvm.internal.l;
import p042bi.D;
import p042bi.p;
import p042bi.v;
import p425ui.e;
import p425ui.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends p021aj.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f28593f = new a(1, 0, 7);

    /* JADX INFO: renamed from: Zi.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0326a {
        public static a a(InputStream inputStream) {
            DataInputStream dataInputStream = new DataInputStream(inputStream);
            f fVar = new f(1, dataInputStream.readInt(), 1);
            ArrayList arrayList = new ArrayList(p.A(fVar, 10));
            Iterator<Integer> it = fVar.iterator();
            while (((e) it).f76981c) {
                ((D) it).a();
                arrayList.add(Integer.valueOf(dataInputStream.readInt()));
            }
            int[] iArrL0 = v.L0(arrayList);
            return new a(Arrays.copyOf(iArrL0, iArrL0.length));
        }
    }

    static {
        new a(new int[0]);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(int... numbers) {
        super(Arrays.copyOf(numbers, numbers.length));
        l.g(numbers, "numbers");
    }
}
