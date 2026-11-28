package ci;

import bi.C10086y;
import java.io.Externalizable;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.Map;
import kotlin.jvm.internal.C19981l;
import p118F9.C1357c;

/* JADX INFO: renamed from: ci.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C10365h implements Externalizable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a */
    public Object f37926a = C10086y.f36820a;

    private final Object readResolve() {
        return this.f37926a;
    }

    @Override // java.io.Externalizable
    public final void readExternal(ObjectInput input) throws IOException {
        C19981l.m26525g(input, "input");
        byte b10 = input.readByte();
        if (b10 != 0) {
            throw new InvalidObjectException(C1357c.m2282a(b10, "Unsupported flags value: "));
        }
        int i10 = input.readInt();
        if (i10 < 0) {
            throw new InvalidObjectException("Illegal size value: " + i10 + '.');
        }
        C10360c c10360c = new C10360c(i10);
        for (int i11 = 0; i11 < i10; i11++) {
            c10360c.put(input.readObject(), input.readObject());
        }
        this.f37926a = c10360c.m14842b();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, java.util.Map] */
    @Override // java.io.Externalizable
    public final void writeExternal(ObjectOutput output) throws IOException {
        C19981l.m26525g(output, "output");
        output.writeByte(0);
        output.writeInt(this.f37926a.size());
        for (Map.Entry entry : this.f37926a.entrySet()) {
            output.writeObject(entry.getKey());
            output.writeObject(entry.getValue());
        }
    }
}
