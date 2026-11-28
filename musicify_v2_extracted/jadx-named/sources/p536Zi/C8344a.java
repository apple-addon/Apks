package p536Zi;

import bi.AbstractC10052D;
import bi.C10077p;
import bi.C10083v;
import java.io.DataInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.jvm.internal.C19981l;
import p552aj.AbstractC8550a;
import p902ui.C23534e;
import p902ui.C23535f;

/* JADX INFO: renamed from: Zi.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C8344a extends AbstractC8550a {

    /* JADX INFO: renamed from: f */
    public static final C8344a f29000f = new C8344a(1, 0, 7);

    /* JADX INFO: renamed from: Zi.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static C8344a m10871a(InputStream inputStream) {
            DataInputStream dataInputStream = new DataInputStream(inputStream);
            C23535f c23535f = new C23535f(1, dataInputStream.readInt(), 1);
            ArrayList arrayList = new ArrayList(C10077p.m14397A(c23535f, 10));
            Iterator<Integer> it = c23535f.iterator();
            while (((C23534e) it).f78737c) {
                ((AbstractC10052D) it).mo2110a();
                arrayList.add(Integer.valueOf(dataInputStream.readInt()));
            }
            int[] iArrM14425L0 = C10083v.m14425L0(arrayList);
            return new C8344a(Arrays.copyOf(iArrM14425L0, iArrM14425L0.length));
        }
    }

    static {
        new C8344a(new int[0]);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8344a(int... numbers) {
        super(Arrays.copyOf(numbers, numbers.length));
        C19981l.m26525g(numbers, "numbers");
    }
}
