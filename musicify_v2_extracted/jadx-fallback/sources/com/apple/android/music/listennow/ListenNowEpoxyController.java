package com.apple.android.music.listennow;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u008a\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0002ó\u0001\b\u0007\u0018\u0000 \u0082\u00022d\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012&\u0012$\u0012\u0004\u0012\u00020\u0006\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00070\u0002\u0018\u00010\u0005\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0001:\u0006\u0083\u0002\u0084\u0002\u0085\u0002B5\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0010¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0010¢\u0006\u0004\b\u001a\u0010\u0019J\u001b\u0010\u001e\u001a\u00020\u00102\n\u0010\u001d\u001a\u00060\u001bj\u0002`\u001cH\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\u00102\u0006\u0010!\u001a\u00020 H\u0014¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u00102\u0006\u0010!\u001a\u00020 H\u0014¢\u0006\u0004\b$\u0010#J}\u0010+\u001a\u00020\u00102\u000e\u0010%\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\b\u0010&\u001a\u0004\u0018\u00010\u00042(\u0010'\u001a$\u0012\u0004\u0012\u00020\u0006\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00070\u0002\u0018\u00010\u00052\u0014\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b\u0018\u00010\u00052\b\u0010)\u001a\u0004\u0018\u00010\t2\b\u0010*\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b+\u0010,J\r\u0010-\u001a\u00020\u0010¢\u0006\u0004\b-\u0010\u0019J7\u00105\u001a\u0004\u0018\u0001042\u0006\u0010.\u001a\u00020\u00032\u0006\u00100\u001a\u00020/2\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u00103\u001a\u000202H\u0002¢\u0006\u0004\b5\u00106Jw\u0010;\u001a\u0002022\u0006\u0010.\u001a\u00020\u00032(\u0010'\u001a$\u0012\u0004\u0012\u00020\u0006\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00070\u0002\u0018\u00010\u00052\u0014\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b\u0018\u00010\u00052\u0006\u00108\u001a\u0002072\u0006\u00100\u001a\u00020/2\u0006\u00109\u001a\u0002022\u0006\u0010:\u001a\u000202H\u0002¢\u0006\u0004\b;\u0010<Jc\u0010?\u001a\u0002022\u0006\u0010.\u001a\u00020\u00032(\u0010'\u001a$\u0012\u0004\u0012\u00020\u0006\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00070\u0002\u0018\u00010\u00052\u0006\u00108\u001a\u0002072\u0006\u00100\u001a\u00020/2\u0006\u00109\u001a\u0002022\b\u0010>\u001a\u0004\u0018\u00010=H\u0002¢\u0006\u0004\b?\u0010@J\u0093\u0001\u0010?\u001a\u0002022\u0006\u0010.\u001a\u00020\u00032(\u0010'\u001a$\u0012\u0004\u0012\u00020\u0006\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00070\u0002\u0018\u00010\u00052\u0006\u00108\u001a\u0002072\u0006\u00100\u001a\u00020/2\u0006\u00109\u001a\u00020228\u0010E\u001a4\u0012\u0004\u0012\u00020B\u0012$\u0012\"\u0012\u001c\u0012\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00060C\u0018\u00010\u0002\u0012\u0004\u0012\u00020D0AH\u0002¢\u0006\u0004\b?\u0010FJ'\u0010J\u001a\u0012\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010I\u0018\u00010H2\u0006\u0010G\u001a\u00020BH\u0002¢\u0006\u0004\bJ\u0010KJ\u001f\u0010M\u001a\u0002072\u0006\u0010L\u001a\u00020B2\u0006\u0010G\u001a\u00020BH\u0002¢\u0006\u0004\bM\u0010NJo\u0010O\u001a\u00020\u00102\u0006\u0010.\u001a\u00020\u00032(\u0010'\u001a$\u0012\u0004\u0012\u00020\u0006\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00070\u0002\u0018\u00010\u00052\u0014\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b\u0018\u00010\u00052\u0006\u00108\u001a\u0002072\u0006\u00100\u001a\u00020/2\u0006\u0010:\u001a\u000202H\u0002¢\u0006\u0004\bO\u0010PJ'\u0010Q\u001a\u00020\u00102\u0006\u0010.\u001a\u00020\u00032\u0006\u00108\u001a\u0002072\u0006\u00100\u001a\u00020/H\u0002¢\u0006\u0004\bQ\u0010RJ'\u0010S\u001a\u00020\u00102\u0006\u0010.\u001a\u00020\u00032\u0006\u00108\u001a\u0002072\u0006\u00100\u001a\u00020/H\u0002¢\u0006\u0004\bS\u0010RJ'\u0010T\u001a\u00020\u00102\u0006\u0010.\u001a\u00020\u00032\u0006\u00108\u001a\u0002072\u0006\u00100\u001a\u00020/H\u0002¢\u0006\u0004\bT\u0010RJ1\u0010U\u001a\u00020\u00102\u0006\u0010.\u001a\u00020\u00032\u0006\u00108\u001a\u0002072\u0006\u00100\u001a\u00020/2\b\u0010>\u001a\u0004\u0018\u00010=H\u0002¢\u0006\u0004\bU\u0010VJ\u0019\u0010X\u001a\u0004\u0018\u00010W2\u0006\u0010L\u001a\u00020\u0003H\u0002¢\u0006\u0004\bX\u0010YJ1\u0010\\\u001a\u00020\u00102\u0006\u0010.\u001a\u00020\u00032\u0006\u0010Z\u001a\u0002022\u0006\u00108\u001a\u0002072\b\u0010[\u001a\u0004\u0018\u000104H\u0002¢\u0006\u0004\b\\\u0010]J\u000f\u0010^\u001a\u00020\u0010H\u0002¢\u0006\u0004\b^\u0010\u0019J!\u0010a\u001a\u00020/2\u0006\u0010_\u001a\u00020\u000b2\b\u0010`\u001a\u0004\u0018\u00010BH\u0002¢\u0006\u0004\ba\u0010bJ\u000f\u0010c\u001a\u00020\u0010H\u0002¢\u0006\u0004\bc\u0010\u0019J;\u0010e\u001a\u0010\u0012\u0004\u0012\u000202\u0012\u0006\u0012\u0004\u0018\u00010\u00060d2\u0006\u0010G\u001a\u00020B2\u0014\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005H\u0002¢\u0006\u0004\be\u0010fJ\u001d\u0010i\u001a\u00020\u00102\f\u0010h\u001a\b\u0012\u0004\u0012\u00020\u00060gH\u0002¢\u0006\u0004\bi\u0010jJ\u000f\u0010k\u001a\u00020\u0010H\u0002¢\u0006\u0004\bk\u0010\u0019JB\u0010s\u001a\u00020\u0010\"\u000e\b\u0000\u0010m\u0018\u0001*\u0006\u0012\u0002\b\u00030l\"\b\b\u0001\u0010o*\u00020n2\u0006\u0010p\u001a\u00028\u00002\u0006\u0010q\u001a\u00028\u00002\u0006\u0010r\u001a\u00028\u0001H\u0082\b¢\u0006\u0004\bs\u0010tJ\u001f\u0010x\u001a\u00020\u00102\u0006\u0010v\u001a\u00020u2\u0006\u0010w\u001a\u00020uH\u0002¢\u0006\u0004\bx\u0010yJ'\u0010~\u001a\u00020\u00102\u0006\u0010{\u001a\u00020z2\u0006\u0010|\u001a\u00020\u00062\u0006\u0010}\u001a\u00020\u0006H\u0002¢\u0006\u0004\b~\u0010\u007fJ\u001b\u0010\u0081\u0001\u001a\u00020\u00102\u0007\u0010\u0080\u0001\u001a\u00020uH\u0002¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001JI\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u0089\u00012\t\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u00062\b\u0010\u0085\u0001\u001a\u00030\u0084\u00012\t\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u00062\t\u0010\u0087\u0001\u001a\u0004\u0018\u00010\u00062\u0007\u0010\u0088\u0001\u001a\u00020\u0006H\u0002¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J(\u0010\u008d\u0001\u001a\u00020\u00102\b\u0010\u0085\u0001\u001a\u00030\u0084\u00012\n\u0010\u008c\u0001\u001a\u0005\u0018\u00010\u0089\u0001H\u0002¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001J=\u0010\u0091\u0001\u001a\u0002022\t\u0010\u008f\u0001\u001a\u0004\u0018\u00010\u00062\t\u0010\u0090\u0001\u001a\u0004\u0018\u00010\u00062\b\u0010\u0085\u0001\u001a\u00030\u0084\u00012\t\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001J,\u0010\u0093\u0001\u001a\u00020\u00102\u0006\u0010.\u001a\u00020\u00032\u0006\u00108\u001a\u0002072\b\u0010[\u001a\u0004\u0018\u000104H\u0002¢\u0006\u0006\b\u0093\u0001\u0010\u0094\u0001J\u0016\u0010\u0095\u0001\u001a\u000202*\u00020\u0003H\u0002¢\u0006\u0006\b\u0095\u0001\u0010\u0096\u0001J\u0019\u0010\u0098\u0001\u001a\u0004\u0018\u00010\u0006*\u00030\u0097\u0001H\u0002¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001J\u0019\u0010\u009a\u0001\u001a\u0004\u0018\u00010\u0006*\u00030\u0097\u0001H\u0002¢\u0006\u0006\b\u009a\u0001\u0010\u0099\u0001J\u0019\u0010\u009b\u0001\u001a\u0004\u0018\u00010\u0006*\u00030\u0097\u0001H\u0002¢\u0006\u0006\b\u009b\u0001\u0010\u0099\u0001J\u0018\u0010\u009c\u0001\u001a\u0004\u0018\u00010\u0006*\u00020BH\u0002¢\u0006\u0006\b\u009c\u0001\u0010\u009d\u0001J\u0019\u0010\u009e\u0001\u001a\u0004\u0018\u00010\u0006*\u00030\u0097\u0001H\u0002¢\u0006\u0006\b\u009e\u0001\u0010\u0099\u0001J\u0018\u0010\u009f\u0001\u001a\u0004\u0018\u00010\u0006*\u00020BH\u0002¢\u0006\u0006\b\u009f\u0001\u0010\u009d\u0001J\u008e\u0001\u0010©\u0001\u001a\u00020\u0010*\u00030 \u00012\u0015\u0010£\u0001\u001a\u0010\u0012\u0005\u0012\u00030¢\u0001\u0012\u0004\u0012\u00020\u00100¡\u00012\u0017\b\u0004\u0010¥\u0001\u001a\u0010\u0012\u0005\u0012\u00030¤\u0001\u0012\u0004\u0012\u00020\u00100¡\u00012\u0017\b\u0004\u0010¦\u0001\u001a\u0010\u0012\u0005\u0012\u00030¤\u0001\u0012\u0004\u0012\u00020\u00100¡\u00012+\b\u0004\u0010¨\u0001\u001a$\u0012\b\u0012\u0006\u0012\u0002\b\u00030l\u0012\u0005\u0012\u00030¤\u0001\u0012\b\u0012\u0006\u0012\u0002\b\u00030l\u0012\u0004\u0012\u00020\u00100§\u0001H\u0082\b¢\u0006\u0006\b©\u0001\u0010ª\u0001R\u0015\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\f\u0010«\u0001R\u0015\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000e\u0010¬\u0001R\u001b\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0011\u0010\u00ad\u0001R\u0015\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0013\u0010®\u0001R\u0017\u0010¯\u0001\u001a\u0002078\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¯\u0001\u0010°\u0001R\u0017\u0010±\u0001\u001a\u0002078\u0002X\u0082\u0004¢\u0006\b\n\u0006\b±\u0001\u0010°\u0001R\u0017\u0010²\u0001\u001a\u0002078\u0002X\u0082\u0004¢\u0006\b\n\u0006\b²\u0001\u0010°\u0001R\u0017\u0010³\u0001\u001a\u0002078\u0002X\u0082\u0004¢\u0006\b\n\u0006\b³\u0001\u0010°\u0001R\u0017\u0010´\u0001\u001a\u0002078\u0002X\u0082\u0004¢\u0006\b\n\u0006\b´\u0001\u0010°\u0001R8\u0010·\u0001\u001a\u0005\u0018\u00010µ\u00012\n\u0010¶\u0001\u001a\u0005\u0018\u00010µ\u00018\u0006@FX\u0086\u000e¢\u0006\u0018\n\u0006\b·\u0001\u0010¸\u0001\u001a\u0006\b¹\u0001\u0010º\u0001\"\u0006\b»\u0001\u0010¼\u0001R\u001b\u0010½\u0001\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b½\u0001\u0010¾\u0001R\u0018\u0010À\u0001\u001a\u00030¿\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÀ\u0001\u0010Á\u0001R&\u0010Ã\u0001\u001a\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u0002070Â\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÃ\u0001\u0010Ä\u0001R\u001d\u0010Å\u0001\u001a\b\u0012\u0004\u0012\u00020\u00060g8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÅ\u0001\u0010Æ\u0001R\u0019\u0010Ç\u0001\u001a\u0002028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÇ\u0001\u0010È\u0001R3\u0010Í\u0001\u001a\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060g\u0012\u0004\u0012\u00020\u00100¡\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÉ\u0001\u0010Ê\u0001\u001a\u0006\bË\u0001\u0010Ì\u0001RG\u0010Ô\u0001\u001a)\u0012\u0005\u0012\u00030Î\u0001\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0006\u0012\u0005\u0012\u00030Ï\u0001\u0012\u0005\u0012\u00030Ð\u00010C\u0012\u0004\u0012\u00020\u00100A8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÑ\u0001\u0010Ê\u0001\u001a\u0006\bÒ\u0001\u0010Ó\u0001RO\u0010×\u0001\u001a:\u00125\u00123\u0012\u0004\u0012\u00020\u0006\u0012\u0005\u0012\u00030Ï\u0001\u0012\u0005\u0012\u00030Ð\u0001 Ö\u0001*\u0018\u0012\u0004\u0012\u00020\u0006\u0012\u0005\u0012\u00030Ï\u0001\u0012\u0005\u0012\u00030Ð\u0001\u0018\u00010C0C0Õ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b×\u0001\u0010Ø\u0001RB\u0010Þ\u0001\u001a$\u0012\u001f\u0012\u001d\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0006\u0012\u0005\u0012\u00030Ï\u0001\u0012\u0005\u0012\u00030Ð\u00010C0Ú\u00010Ù\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÛ\u0001\u0010Ê\u0001\u001a\u0006\bÜ\u0001\u0010Ý\u0001R&\u0010â\u0001\u001a\b\u0012\u0004\u0012\u00020\u00060g8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bß\u0001\u0010Ê\u0001\u001a\u0006\bà\u0001\u0010á\u0001R!\u0010ç\u0001\u001a\u00030ã\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bä\u0001\u0010Ê\u0001\u001a\u0006\bå\u0001\u0010æ\u0001R&\u0010ê\u0001\u001a\b\u0012\u0004\u0012\u00020 0g8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bè\u0001\u0010Ê\u0001\u001a\u0006\bé\u0001\u0010á\u0001R!\u0010ï\u0001\u001a\u00030ë\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bì\u0001\u0010Ê\u0001\u001a\u0006\bí\u0001\u0010î\u0001R&\u0010ò\u0001\u001a\b\u0012\u0004\u0012\u00020\u00060g8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bð\u0001\u0010Ê\u0001\u001a\u0006\bñ\u0001\u0010á\u0001R\u0018\u0010ô\u0001\u001a\u00030ó\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bô\u0001\u0010õ\u0001R\u001c\u0010÷\u0001\u001a\u0005\u0018\u00010ö\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b÷\u0001\u0010ø\u0001R\u0018\u0010ú\u0001\u001a\u00030ù\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bú\u0001\u0010û\u0001R\u0018\u0010ý\u0001\u001a\u00030ü\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bý\u0001\u0010þ\u0001R\u0018\u0010\u0080\u0002\u001a\u00030ÿ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0080\u0002\u0010\u0081\u0002¨\u0006\u0086\u0002"}, d2 = {"Lcom/apple/android/music/listennow/ListenNowEpoxyController;", "Lcom/apple/android/music/common/recyclerview/Typed6EpoxyController;", "", "Lcom/apple/android/music/mediaapi/models/Recommendation;", "Lcom/apple/android/music/mediaapi/models/SocialProfile;", "", "", "Lcom/apple/android/music/utils/t0;", "Lcom/apple/android/music/mediaapi/models/internals/InflectionPoints;", "Lcom/apple/android/music/model/BaseCollectionItemView;", "Lcom/apple/android/music/listennow/b;", "Landroid/content/Context;", "mCtx", "Lcom/apple/android/music/listennow/ListenNowViewModel;", "mViewModel", "Lkotlin/Function0;", "", "onShowLocationPicker", "LXa/b;", "mSocialBadging", "Landroidx/lifecycle/C;", "viewLifecycleOwner", "<init>", "(Landroid/content/Context;Lcom/apple/android/music/listennow/ListenNowViewModel;Loi/a;LXa/b;Landroidx/lifecycle/C;)V", "pauseMotion", "()V", "restartMotion", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "exception", "onExceptionSwallowed", "(Ljava/lang/RuntimeException;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "onAttachedToRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "onDetachedFromRecyclerView", "recommendations", "userProfile", "badgingMap", "idToInflectionPtsMap", "upsellBanner", "config", "buildModels", "(Ljava/util/List;Lcom/apple/android/music/mediaapi/models/SocialProfile;Ljava/util/Map;Ljava/util/Map;Lcom/apple/android/music/model/BaseCollectionItemView;Lcom/apple/android/music/listennow/b;)V", "onListenNowTabShown", "reco", "Lcom/apple/android/music/common/S0;", "viewCtrl", "headerTitle", "", "includeBottomMargin", "LN8/c$b;", "addSectionHeader", "(Lcom/apple/android/music/mediaapi/models/Recommendation;Lcom/apple/android/music/common/S0;Ljava/lang/String;Z)LN8/c$b;", "", "index", "isMediaLibReady", "isMotionEnabled", "buildPowerSwoosh", "(Lcom/apple/android/music/mediaapi/models/Recommendation;Ljava/util/Map;Ljava/util/Map;ILcom/apple/android/music/common/S0;ZZ)Z", "Lj8/B;", "concertLocationSnapshot", "buildStandardSwoosh", "(Lcom/apple/android/music/mediaapi/models/Recommendation;Ljava/util/Map;ILcom/apple/android/music/common/S0;ZLj8/B;)Z", "Lkotlin/Function2;", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "Lai/u;", "Lcom/airbnb/epoxy/l;", "modelCollector", "(Lcom/apple/android/music/mediaapi/models/Recommendation;Ljava/util/Map;ILcom/apple/android/music/common/S0;ZLoi/p;)Z", "entity", "Landroidx/lifecycle/K;", "", "createMLArtworkObserver", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Landroidx/lifecycle/K;", "recommendation", "getInstanceCount", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;)I", "buildSuperHero", "(Lcom/apple/android/music/mediaapi/models/Recommendation;Ljava/util/Map;Ljava/util/Map;ILcom/apple/android/music/common/S0;Z)V", "buildRecommendedFriendsSwoosh", "(Lcom/apple/android/music/mediaapi/models/Recommendation;ILcom/apple/android/music/common/S0;)V", "buildFriendsUpsell", "buildCircleCoverShelf", "buildInContentConcertTooltip", "(Lcom/apple/android/music/mediaapi/models/Recommendation;ILcom/apple/android/music/common/S0;Lj8/B;)V", "Lcom/apple/android/music/listennow/ListenNowEpoxyController$c;", "getConcertTooltipConfig", "(Lcom/apple/android/music/mediaapi/models/Recommendation;)Lcom/apple/android/music/listennow/ListenNowEpoxyController$c;", "hasLocationSet", "seeAllImpression", "buildConcertTooltip", "(Lcom/apple/android/music/mediaapi/models/Recommendation;ZILN8/c$b;)V", "handleTooltipDismiss", "ctx", "parent", "getViewController", "(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/common/S0;", "listenToMediaLibraryState", "Lkotlin/Pair;", "checkForLiveEvent", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;)Lkotlin/Pair;", "", "ids", "lookupInflectionPoints", "(Ljava/util/Set;)V", "refreshInflectionPoints", "Lcom/airbnb/epoxy/w;", "T", "Landroidx/databinding/ViewDataBinding;", "S", "currentModel", "previouslyBoundModel", "binding", "checkToAnimateLiveBadging", "(Lcom/airbnb/epoxy/w;Lcom/airbnb/epoxy/w;Landroidx/databinding/ViewDataBinding;)V", "Landroid/view/View;", "appearingView", "hiddenView", "animateLiveBadgingTransition", "(Landroid/view/View;Landroid/view/View;)V", "Landroid/widget/TextView;", "updateView", "previousValue", "currentValue", "animateLiveBadgingUpdate", "(Landroid/widget/TextView;Ljava/lang/String;Ljava/lang/String;)V", "expiredView", "animateLiveBadgingExpiration", "(Landroid/view/View;)V", "videoAssetUrl", "Landroid/view/TextureView;", "videoTexture", "cardTitle", "entityId", "eventLocationType", "Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;", "prepareVideoForCard", "(Ljava/lang/String;Landroid/view/TextureView;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;", "compEvent", "cleanupVideoForCard", "(Landroid/view/TextureView;Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;)V", "currentVideoAssetUrl", "previousVideoAssetUrl", "cardNeedsVideoPreparation", "(Ljava/lang/String;Ljava/lang/String;Landroid/view/TextureView;Ljava/lang/String;)Z", "logRecommendationImpression", "(Lcom/apple/android/music/mediaapi/models/Recommendation;ILN8/c$b;)V", "hasExplanations", "(Lcom/apple/android/music/mediaapi/models/Recommendation;)Z", "Lcom/apple/android/music/mediaapi/models/Playlist;", "getChinTitle", "(Lcom/apple/android/music/mediaapi/models/Playlist;)Ljava/lang/String;", "getChinSubtitle", "getChinDescription", "getPowerSwooshSubtitle", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;", "getChinAccessibilitySubtitle", "getMetricsKind", "Lcom/airbnb/epoxy/X;", "Lkotlin/Function1;", "", "modelInitializer", "Lcom/airbnb/epoxy/l$a;", "handleViewAttached", "handleViewDetached", "Lkotlin/Function3;", "handleBind", "superHeroContainerA", "(Lcom/airbnb/epoxy/X;Loi/l;Loi/l;Loi/l;Loi/q;)V", "Landroid/content/Context;", "Lcom/apple/android/music/listennow/ListenNowViewModel;", "Loi/a;", "LXa/b;", "POWER_SWOOSH_ITEMS_ON_SCREEN", "I", "STANDARD_SWOOSH_ITEMS_ON_SCREEN", "endSpacing", "itemSpacing", "peek", "LN8/d;", "logger", "impressionLogger", "LN8/d;", "getImpressionLogger", "()LN8/d;", "setImpressionLogger", "(LN8/d;)V", "mViewLifecycleOwner", "Landroidx/lifecycle/C;", "Lq8/W2;", "mBindingComp", "Lq8/W2;", "", "duplicateIds", "Ljava/util/Map;", "mInflectionPtsLookupIds", "Ljava/util/Set;", "mInflectionPtRefreshRequested", "Z", "debouncedLookupInflectionPoints$delegate", "Lai/k;", "getDebouncedLookupInflectionPoints", "()Loi/l;", "debouncedLookupInflectionPoints", "", "Lcom/apple/android/music/listennow/ListenNowEpoxyController$d;", "Ljava/util/Date;", "countDownToLiveEvent$delegate", "getCountDownToLiveEvent", "()Loi/p;", "countDownToLiveEvent", "Ljava/util/TreeSet;", "kotlin.jvm.PlatformType", "mUpcomingLiveEvents", "Ljava/util/TreeSet;", "Landroidx/lifecycle/MutableLiveData;", "Ljava/util/NavigableSet;", "mUpcomingEventsLiveData$delegate", "getMUpcomingEventsLiveData", "()Landroidx/lifecycle/MutableLiveData;", "mUpcomingEventsLiveData", "mRecommendationsToRefresh$delegate", "getMRecommendationsToRefresh", "()Ljava/util/Set;", "mRecommendationsToRefresh", "LAh/a;", "mCompDisposable$delegate", "getMCompDisposable", "()LAh/a;", "mCompDisposable", "mImpressionRecyclerViews$delegate", "getMImpressionRecyclerViews", "mImpressionRecyclerViews", "LXa/c;", "mSocialHelper$delegate", "getMSocialHelper", "()LXa/c;", "mSocialHelper", "mRemovedRecommendedFriendIds$delegate", "getMRemovedRecommendedFriendIds", "mRemovedRecommendedFriendIds", "com/apple/android/music/listennow/ListenNowEpoxyController$f0", "mRecyclerViewAttachStateChangeListener", "Lcom/apple/android/music/listennow/ListenNowEpoxyController$f0;", "Lcom/airbnb/epoxy/c0;", "mModelBuildLstnr", "Lcom/airbnb/epoxy/c0;", "LY7/b;", "mMotionMgrRegistry", "LY7/b;", "Lc8/c;", "mEpoxyVisRegistry", "Lc8/c;", "Lcom/airbnb/epoxy/M;", "mParentVisibilityTracker", "Lcom/airbnb/epoxy/M;", "Companion", "b", "c", "d", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ListenNowEpoxyController extends com.apple.android.music.common.recyclerview.Typed6EpoxyController<java.util.List<? extends com.apple.android.music.mediaapi.models.Recommendation>, com.apple.android.music.mediaapi.models.SocialProfile, java.util.Map<java.lang.String, ? extends java.util.List<? extends com.apple.android.music.utils.C4175t0<? extends java.lang.String, com.apple.android.music.mediaapi.models.SocialProfile>>>, java.util.Map<java.lang.String, ? extends com.apple.android.music.mediaapi.models.internals.InflectionPoints>, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.listennow.C3752b> {
    public static final int $stable = 8;
    public static final com.apple.android.music.listennow.ListenNowEpoxyController.C3726b Companion = null;
    public static final int MAX_TEXT_DISPLAY_LENGTH = 200;
    public static final float MOTION_START_HEIGHT_PERCENT = 99.0f;
    public static final float MOTION_START_WIDTH_PERCENT = 60.0f;
    private static final int PARTIAL_IMPRESSION_THRESHOLD = 20;
    private static final java.lang.String TAG = "ListenNowEpoxyController";
    public static final float TOP_PICKS_EXPLICIT_BADGE_ALPHA = 0.5f;
    private final int POWER_SWOOSH_ITEMS_ON_SCREEN;
    private final int STANDARD_SWOOSH_ITEMS_ON_SCREEN;
    private final p020ai.k countDownToLiveEvent$delegate;
    private final p020ai.k debouncedLookupInflectionPoints$delegate;
    private final java.util.Map<java.lang.String, java.lang.Integer> duplicateIds;
    private final int endSpacing;
    private N8.d impressionLogger;
    private final int itemSpacing;
    private final p338q8.W2 mBindingComp;
    private final p020ai.k mCompDisposable$delegate;
    private final android.content.Context mCtx;
    private final p054c8.c mEpoxyVisRegistry;
    private final p020ai.k mImpressionRecyclerViews$delegate;
    private boolean mInflectionPtRefreshRequested;
    private final java.util.Set<java.lang.String> mInflectionPtsLookupIds;
    private com.airbnb.epoxy.c0 mModelBuildLstnr;
    private final Y7.b mMotionMgrRegistry;
    private final com.airbnb.epoxy.M mParentVisibilityTracker;
    private final p020ai.k mRecommendationsToRefresh$delegate;
    private final com.apple.android.music.listennow.ListenNowEpoxyController.f0 mRecyclerViewAttachStateChangeListener;
    private final p020ai.k mRemovedRecommendedFriendIds$delegate;
    private final Xa.b mSocialBadging;
    private final p020ai.k mSocialHelper$delegate;
    private final p020ai.k mUpcomingEventsLiveData$delegate;
    private final java.util.TreeSet<p020ai.u<java.lang.String, com.apple.android.music.listennow.ListenNowEpoxyController.EnumC3728d, java.util.Date>> mUpcomingLiveEvents;
    private androidx.lifecycle.C mViewLifecycleOwner;
    private final com.apple.android.music.listennow.ListenNowViewModel mViewModel;
    private final p308oi.a<kotlin.Unit> onShowLocationPicker;
    private final int peek;

    /* JADX INFO: compiled from: MusicApp */
    public static final class A implements com.airbnb.epoxy.i0<com.apple.android.music.M0, com.airbnb.epoxy.AbstractC3235l.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.listennow.ListenNowEpoxyController f44866a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f44867b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.Recommendation f44868c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f44869d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.internals.EditorialVideo f44870e;

        public A(com.apple.android.music.listennow.ListenNowEpoxyController r1, com.apple.android.music.mediaapi.models.MediaEntity r2, com.apple.android.music.mediaapi.models.Recommendation r3, java.lang.String r4, com.apple.android.music.mediaapi.models.internals.EditorialVideo r5) {
                r0 = this;
                r0.<init>()
                r0.f44866a = r1
                r0.f44867b = r2
                r0.f44868c = r3
                r0.f44869d = r4
                r0.f44870e = r5
                return
        }

        @Override // com.airbnb.epoxy.i0
        public final void g(com.airbnb.epoxy.AbstractC3245w r12, com.airbnb.epoxy.AbstractC3235l.a r13, int r14) {
                r11 = this;
                r0 = 0
                r1 = 1
                com.apple.android.music.M0 r12 = (com.apple.android.music.M0) r12
                com.airbnb.epoxy.l$a r13 = (com.airbnb.epoxy.AbstractC3235l.a) r13
                r12 = 0
                if (r13 == 0) goto Lc
                androidx.databinding.ViewDataBinding r13 = r13.f37500a
                goto Ld
            Lc:
                r13 = r12
            Ld:
                boolean r2 = r13 instanceof p338q8.AbstractC6233zb
                if (r2 == 0) goto L14
                q8.zb r13 = (p338q8.AbstractC6233zb) r13
                goto L15
            L14:
                r13 = r12
            L15:
                if (r13 == 0) goto Lce
                java.lang.String r2 = "explanation"
                com.apple.android.music.common.views.CustomTextView r3 = r13.f74059a0
                if (r14 == 0) goto Lbc
                if (r14 == r1) goto Lab
                com.apple.android.music.listennow.ListenNowEpoxyController r2 = r11.f44866a
                com.apple.android.music.mediaapi.models.MediaEntity r3 = r11.f44867b
                com.apple.android.music.mediaapi.models.Recommendation r10 = r11.f44868c
                r4 = 5
                if (r14 == r4) goto L3b
                r11 = 6
                if (r14 == r11) goto L2d
                goto Lce
            L2d:
                N8.d r11 = r2.getImpressionLogger()
                if (r11 == 0) goto Lce
                java.lang.String r12 = r10.getId()
                r11.i(r3, r12)
                return
            L3b:
                Xa.b r14 = com.apple.android.music.listennow.ListenNowEpoxyController.access$getMSocialBadging$p(r2)
                r14.a(r3)
                N8.d r14 = r2.getImpressionLogger()
                if (r14 == 0) goto L51
                java.lang.String r4 = r10.getId()
                N8.c r14 = r14.d(r3, r4)
                goto L52
            L51:
                r14 = r12
            L52:
                if (r14 != 0) goto La7
                r14 = 2131363718(0x7f0a0786, float:1.8347253E38)
                android.view.View r4 = r13.f30564d
                java.lang.Object r14 = r4.getTag(r14)
                boolean r4 = r14 instanceof java.lang.Integer
                if (r4 == 0) goto L64
                java.lang.Integer r14 = (java.lang.Integer) r14
                goto L65
            L64:
                r14 = r12
            L65:
                if (r14 == 0) goto L6d
                int r14 = r14.intValue()
            L6b:
                r5 = r14
                goto L6f
            L6d:
                r14 = -1
                goto L6b
            L6f:
                java.lang.String r7 = r10.getId()
                java.lang.String r6 = "PosterItem"
                r9 = 96
                android.view.View r4 = r13.f30564d
                r8 = 0
                N8.c$b r13 = com.apple.android.music.metrics.c.c(r3, r4, r5, r6, r7, r8, r9)
                java.lang.String r14 = r3.getExplanation()
                r13.f13242j = r14
                java.lang.String r14 = r11.f44869d
                r13.f13243k = r14
                com.apple.android.music.mediaapi.models.internals.EditorialVideo r11 = r11.f44870e
                if (r11 == 0) goto L90
                java.lang.String r12 = r11.getHlsVideoUrl()
            L90:
                if (r12 == 0) goto L93
                r0 = r1
            L93:
                r13.l = r0
                N8.d r11 = r2.getImpressionLogger()
                if (r11 == 0) goto Lce
                N8.c r12 = r13.a()
                java.lang.String r13 = r10.getId()
                r11.k(r12, r13)
                return
            La7:
                r14.a()
                return
            Lab:
                kotlin.jvm.internal.l.f(r3, r2)
                int r11 = r3.getVisibility()
                if (r11 != 0) goto Lce
                android.view.View[] r11 = new android.view.View[r1]
                r11[r0] = r3
                com.apple.android.music.player.f1.e(r11)
                return
            Lbc:
                kotlin.jvm.internal.l.f(r3, r2)
                int r11 = r3.getVisibility()
                if (r11 != 0) goto Lce
                android.graphics.PorterDuff$Mode r11 = android.graphics.PorterDuff.Mode.ADD
                android.view.View[] r11 = new android.view.View[r1]
                r11[r0] = r3
                com.apple.android.music.player.f1.k(r11)
            Lce:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class B extends com.apple.android.music.N0 {

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        public final /* synthetic */ kotlin.jvm.internal.F<com.apple.android.music.figarometrics.events.ComponentRenderEvent> f44871f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.listennow.ListenNowEpoxyController f44872g0;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f44873h0;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f44874i0;

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f44875j0;

        public B(kotlin.jvm.internal.F<com.apple.android.music.figarometrics.events.ComponentRenderEvent> r1, com.apple.android.music.listennow.ListenNowEpoxyController r2, java.lang.String r3, java.lang.String r4, com.apple.android.music.mediaapi.models.MediaEntity r5) {
                r0 = this;
                r0.f44871f0 = r1
                r0.f44872g0 = r2
                r0.f44873h0 = r3
                r0.f44874i0 = r4
                r0.f44875j0 = r5
                r0.<init>()
                return
        }

        @Override // com.airbnb.epoxy.D
        public final /* bridge */ /* synthetic */ void E(com.airbnb.epoxy.AbstractC3243u r1) {
                r0 = this;
                com.airbnb.epoxy.l$a r1 = (com.airbnb.epoxy.AbstractC3235l.a) r1
                r0.N(r1)
                return
        }

        @Override // com.airbnb.epoxy.D
        public final /* bridge */ /* synthetic */ void F(com.airbnb.epoxy.AbstractC3243u r1) {
                r0 = this;
                com.airbnb.epoxy.l$a r1 = (com.airbnb.epoxy.AbstractC3235l.a) r1
                r0.O(r1)
                return
        }

        @Override // com.airbnb.epoxy.AbstractC3235l
        public final void J(com.airbnb.epoxy.AbstractC3235l.a r8, com.airbnb.epoxy.AbstractC3245w<?> r9) {
                r7 = this;
                java.lang.String r0 = "holder"
                kotlin.jvm.internal.l.g(r8, r0)
                super.J(r8, r9)
                androidx.databinding.ViewDataBinding r8 = r8.f37500a
                kotlin.jvm.internal.l.d(r8)
                com.apple.android.music.listennow.ListenNowEpoxyController r0 = r7.f44872g0
                java.lang.String r1 = "upcomingTime(...)"
                java.lang.String r2 = "liveBadge"
                java.lang.String r3 = "upcomingText"
                boolean r4 = r9 instanceof com.apple.android.music.N0
                if (r4 == 0) goto Ldf
                boolean r4 = r8 instanceof p338q8.Bb
                if (r4 == 0) goto Ldf
                r4 = r9
                com.apple.android.music.N0 r4 = (com.apple.android.music.N0) r4
                java.lang.String r5 = r4.f38122d0
                if (r5 == 0) goto L4d
                int r5 = r5.length()
                if (r5 <= 0) goto L4d
                java.lang.Boolean r5 = r7.f38120b0
                boolean r5 = r5.booleanValue()
                if (r5 == 0) goto L4d
                r1 = r8
                q8.Bb r1 = (p338q8.Bb) r1
                q8.D3 r5 = r1.f69642k0
                com.apple.android.music.common.views.CustomTextView r6 = r5.f69756X
                java.lang.String r4 = r4.f38122d0
                r6.setText(r4)
                android.view.View r1 = r1.f69638g0
                kotlin.jvm.internal.l.f(r1, r2)
                com.apple.android.music.common.views.CustomTextView r2 = r5.f69756X
                kotlin.jvm.internal.l.f(r2, r3)
                com.apple.android.music.listennow.ListenNowEpoxyController.access$animateLiveBadgingTransition(r0, r1, r2)
                goto L10b
            L4d:
                java.lang.Boolean r5 = r4.f38120b0
                boolean r5 = r5.booleanValue()
                if (r5 == 0) goto L73
                java.lang.String r5 = r7.f38122d0
                if (r5 == 0) goto L73
                int r5 = r5.length()
                if (r5 <= 0) goto L73
                r1 = r8
                q8.Bb r1 = (p338q8.Bb) r1
                q8.D3 r4 = r1.f69642k0
                com.apple.android.music.common.views.CustomTextView r4 = r4.f69756X
                kotlin.jvm.internal.l.f(r4, r3)
                android.view.View r1 = r1.f69638g0
                kotlin.jvm.internal.l.f(r1, r2)
                com.apple.android.music.listennow.ListenNowEpoxyController.access$animateLiveBadgingTransition(r0, r4, r1)
                goto L10b
            L73:
                java.lang.Boolean r5 = r4.f38120b0
                boolean r5 = r5.booleanValue()
                if (r5 == 0) goto L90
                java.lang.Boolean r5 = r7.f38120b0
                boolean r5 = r5.booleanValue()
                if (r5 != 0) goto L90
                r1 = r8
                q8.Bb r1 = (p338q8.Bb) r1
                android.view.View r1 = r1.f69638g0
                kotlin.jvm.internal.l.f(r1, r2)
                com.apple.android.music.listennow.ListenNowEpoxyController.access$animateLiveBadgingExpiration(r0, r1)
                goto L10b
            L90:
                java.lang.String r2 = r4.f38122d0
                if (r2 == 0) goto Lb9
                int r2 = r2.length()
                if (r2 <= 0) goto Lb9
                java.lang.String r2 = r7.f38122d0
                if (r2 == 0) goto La4
                int r2 = r2.length()
                if (r2 != 0) goto Lb9
            La4:
                r1 = r8
                q8.Bb r1 = (p338q8.Bb) r1
                q8.D3 r1 = r1.f69642k0
                com.apple.android.music.common.views.CustomTextView r2 = r1.f69756X
                java.lang.String r4 = r4.f38122d0
                r2.setText(r4)
                com.apple.android.music.common.views.CustomTextView r1 = r1.f69756X
                kotlin.jvm.internal.l.f(r1, r3)
                com.apple.android.music.listennow.ListenNowEpoxyController.access$animateLiveBadgingExpiration(r0, r1)
                goto L10b
            Lb9:
                java.lang.String r2 = r4.f38122d0
                if (r2 == 0) goto L10b
                java.lang.String r5 = r7.f38122d0
                if (r5 == 0) goto L10b
                boolean r2 = r2.equals(r5)
                if (r2 != 0) goto L10b
                r2 = r8
                q8.Bb r2 = (p338q8.Bb) r2
                q8.D3 r2 = r2.f69642k0
                com.apple.android.music.common.views.CustomTextView r2 = r2.f69756X
                kotlin.jvm.internal.l.f(r2, r3)
                java.lang.String r3 = r4.f38122d0
                kotlin.jvm.internal.l.f(r3, r1)
                java.lang.String r4 = r7.f38122d0
                kotlin.jvm.internal.l.f(r4, r1)
                com.apple.android.music.listennow.ListenNowEpoxyController.access$animateLiveBadgingUpdate(r0, r2, r3, r4)
                goto L10b
            Ldf:
                com.apple.android.music.listennow.ListenNowEpoxyController.access$getTAG$cp()
                kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
                java.lang.Class<com.apple.android.music.listennow.ListenNowEpoxyController$B> r2 = com.apple.android.music.listennow.ListenNowEpoxyController.B.class
                vi.d r2 = r1.b(r2)
                r2.i()
                java.lang.Class r2 = r9.getClass()
                vi.d r2 = r1.b(r2)
                r2.i()
                java.lang.Class r2 = r8.getClass()
                vi.d r1 = r1.b(r2)
                r1.i()
                java.lang.Throwable r1 = new java.lang.Throwable
                r1.<init>()
                r1.fillInStackTrace()
            L10b:
                boolean r1 = r9 instanceof com.apple.android.music.N0
                if (r1 == 0) goto L14a
                boolean r1 = r8 instanceof p338q8.Bb
                if (r1 == 0) goto L14a
                java.lang.String r1 = r7.f38110M
                com.apple.android.music.N0 r9 = (com.apple.android.music.N0) r9
                java.lang.String r9 = r9.f38110M
                q8.Bb r8 = (p338q8.Bb) r8
                java.lang.String r2 = "videoTexture"
                android.view.TextureView r8 = r8.f69643l0
                kotlin.jvm.internal.l.f(r8, r2)
                java.lang.String r2 = r7.f44874i0
                java.lang.String r3 = r7.f44873h0
                if (r3 != 0) goto L12a
                r4 = r2
                goto L12b
            L12a:
                r4 = r3
            L12b:
                boolean r9 = com.apple.android.music.listennow.ListenNowEpoxyController.access$cardNeedsVideoPreparation(r0, r1, r9, r8, r4)
                if (r9 == 0) goto L14a
                com.apple.android.music.listennow.ListenNowEpoxyController.access$getTAG$cp()
                java.lang.String r1 = r7.f38110M
                if (r3 != 0) goto L139
                r3 = r2
            L139:
                com.apple.android.music.mediaapi.models.MediaEntity r9 = r7.f44875j0
                java.lang.String r4 = r9.getId()
                java.lang.String r5 = "PosterItem"
                r2 = r8
                com.apple.android.music.figarometrics.events.ComponentRenderEvent r8 = com.apple.android.music.listennow.ListenNowEpoxyController.access$prepareVideoForCard(r0, r1, r2, r3, r4, r5)
                kotlin.jvm.internal.F<com.apple.android.music.figarometrics.events.ComponentRenderEvent> r7 = r7.f44871f0
                r7.f62969a = r8
            L14a:
                return
        }

        public final void N(com.airbnb.epoxy.AbstractC3235l.a r7) {
                r6 = this;
                java.lang.String r0 = "vh"
                kotlin.jvm.internal.l.g(r7, r0)
                androidx.databinding.ViewDataBinding r7 = r7.f37500a
                boolean r0 = r7 instanceof p338q8.Bb
                if (r0 == 0) goto Le
                q8.Bb r7 = (p338q8.Bb) r7
                goto Lf
            Le:
                r7 = 0
            Lf:
                if (r7 == 0) goto L33
                java.lang.String r1 = r7.f69647p0
                java.lang.String r0 = "videoTexture"
                android.view.TextureView r2 = r7.f69643l0
                kotlin.jvm.internal.l.f(r2, r0)
                java.lang.String r7 = r6.f44873h0
                if (r7 != 0) goto L20
                java.lang.String r7 = r6.f44874i0
            L20:
                r3 = r7
                com.apple.android.music.mediaapi.models.MediaEntity r7 = r6.f44875j0
                java.lang.String r4 = r7.getId()
                java.lang.String r5 = "PosterItem"
                com.apple.android.music.listennow.ListenNowEpoxyController r0 = r6.f44872g0
                com.apple.android.music.figarometrics.events.ComponentRenderEvent r7 = com.apple.android.music.listennow.ListenNowEpoxyController.access$prepareVideoForCard(r0, r1, r2, r3, r4, r5)
                kotlin.jvm.internal.F<com.apple.android.music.figarometrics.events.ComponentRenderEvent> r6 = r6.f44871f0
                r6.f62969a = r7
            L33:
                return
        }

        public final void O(com.airbnb.epoxy.AbstractC3235l.a r2) {
                r1 = this;
                java.lang.String r0 = "vh"
                kotlin.jvm.internal.l.g(r2, r0)
                androidx.databinding.ViewDataBinding r2 = r2.f37500a
                boolean r0 = r2 instanceof p338q8.Bb
                if (r0 == 0) goto Le
                q8.Bb r2 = (p338q8.Bb) r2
                goto Lf
            Le:
                r2 = 0
            Lf:
                if (r2 == 0) goto L23
                java.lang.String r0 = "videoTexture"
                android.view.TextureView r2 = r2.f69643l0
                kotlin.jvm.internal.l.f(r2, r0)
                kotlin.jvm.internal.F<com.apple.android.music.figarometrics.events.ComponentRenderEvent> r0 = r1.f44871f0
                T r0 = r0.f62969a
                com.apple.android.music.figarometrics.events.ComponentRenderEvent r0 = (com.apple.android.music.figarometrics.events.ComponentRenderEvent) r0
                com.apple.android.music.listennow.ListenNowEpoxyController r1 = r1.f44872g0
                com.apple.android.music.listennow.ListenNowEpoxyController.access$cleanupVideoForCard(r1, r2, r0)
            L23:
                return
        }

        @Override // com.airbnb.epoxy.AbstractC3235l, com.airbnb.epoxy.AbstractC3245w
        public final /* bridge */ /* synthetic */ void f(com.airbnb.epoxy.AbstractC3243u r1, com.airbnb.epoxy.AbstractC3245w r2) {
                r0 = this;
                com.airbnb.epoxy.l$a r1 = (com.airbnb.epoxy.AbstractC3235l.a) r1
                r0.J(r1, r2)
                return
        }

        @Override // com.airbnb.epoxy.AbstractC3235l, com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
        public final /* bridge */ /* synthetic */ void h(com.airbnb.epoxy.AbstractC3245w r1, java.lang.Object r2) {
                r0 = this;
                com.airbnb.epoxy.l$a r2 = (com.airbnb.epoxy.AbstractC3235l.a) r2
                r0.J(r2, r1)
                return
        }

        @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
        public final /* bridge */ /* synthetic */ void u(java.lang.Object r1) {
                r0 = this;
                com.airbnb.epoxy.l$a r1 = (com.airbnb.epoxy.AbstractC3235l.a) r1
                r0.N(r1)
                return
        }

        @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
        public final /* bridge */ /* synthetic */ void v(java.lang.Object r1) {
                r0 = this;
                com.airbnb.epoxy.l$a r1 = (com.airbnb.epoxy.AbstractC3235l.a) r1
                r0.O(r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class C implements com.airbnb.epoxy.b0<com.apple.android.music.N0, com.airbnb.epoxy.AbstractC3235l.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.lang.Integer f44876a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public java.lang.Integer f44877b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f44878c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.listennow.ListenNowEpoxyController f44879d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.Recommendation f44880e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.internals.EditorialCard f44881f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f44882g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f44883h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.internals.EditorialVideo f44884j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final /* synthetic */ boolean f44885k;
        public final /* synthetic */ com.apple.android.music.common.S0 l;

        public C(com.apple.android.music.mediaapi.models.MediaEntity r1, com.apple.android.music.listennow.ListenNowEpoxyController r2, com.apple.android.music.mediaapi.models.Recommendation r3, com.apple.android.music.mediaapi.models.internals.EditorialCard r4, java.lang.String r5, java.lang.String r6, com.apple.android.music.mediaapi.models.internals.EditorialVideo r7, boolean r8, com.apple.android.music.common.S0 r9) {
                r0 = this;
                r0.<init>()
                r0.f44878c = r1
                r0.f44879d = r2
                r0.f44880e = r3
                r0.f44881f = r4
                r0.f44882g = r5
                r0.f44883h = r6
                r0.f44884j = r7
                r0.f44885k = r8
                r0.l = r9
                return
        }

        public final void a(p338q8.Bb r6) {
                r5 = this;
                java.lang.Integer r0 = r5.f44876a
                r1 = 2
                r2 = 1
                if (r0 == 0) goto L1e
                java.lang.String r3 = r6.f69650s0
                boolean r3 = android.text.TextUtils.isEmpty(r3)
                if (r3 == 0) goto L10
                r3 = 3
                goto L19
            L10:
                int r3 = r0.intValue()
                if (r3 != r2) goto L18
                r3 = r1
                goto L19
            L18:
                r3 = r2
            L19:
                com.apple.android.music.common.views.CustomTextView r4 = r6.f69640i0
                r4.setMaxLines(r3)
            L1e:
                java.lang.Integer r3 = r5.f44877b
                if (r0 == 0) goto L40
                if (r3 == 0) goto L40
                int r0 = r0.intValue()
                int r3 = r3.intValue()
                int r3 = r3 + r0
                com.apple.android.music.common.views.CustomTextView r6 = r6.f69631Z
                if (r3 == r2) goto L3d
                if (r3 == r1) goto L39
                r0 = 8
                r6.setVisibility(r0)
                goto L40
            L39:
                r6.setMaxLines(r2)
                goto L40
            L3d:
                r6.setMaxLines(r1)
            L40:
                r6 = 0
                r5.f44876a = r6
                r5.f44877b = r6
                return
        }

        @Override // com.airbnb.epoxy.b0
        public final void onModelBound(com.airbnb.epoxy.AbstractC3245w r11, com.airbnb.epoxy.AbstractC3235l.a r12, int r13) {
                r10 = this;
                r1 = r11
                com.apple.android.music.N0 r1 = (com.apple.android.music.N0) r1
                com.airbnb.epoxy.l$a r12 = (com.airbnb.epoxy.AbstractC3235l.a) r12
                r11 = 0
                if (r12 == 0) goto Lb
                androidx.databinding.ViewDataBinding r12 = r12.f37500a
                goto Lc
            Lb:
                r12 = r11
            Lc:
                boolean r0 = r12 instanceof p338q8.Bb
                if (r0 == 0) goto L13
                q8.Bb r12 = (p338q8.Bb) r12
                goto L14
            L13:
                r12 = r11
            L14:
                if (r12 == 0) goto Lc3
                C3.d r0 = new C3.d
                r2 = 2
                r0.<init>(r10, r2, r12)
                com.apple.android.music.common.views.CustomTextView r2 = r12.f69641j0
                r2.post(r0)
                C3.e r0 = new C3.e
                r2 = 4
                r0.<init>(r10, r2, r12)
                com.apple.android.music.common.views.CustomTextView r2 = r12.f69640i0
                r2.post(r0)
                com.apple.android.music.mediaapi.models.MediaEntity r3 = r10.f44878c
                boolean r0 = r3 instanceof com.apple.android.music.mediaapi.models.Playlist
                r4 = r2
                com.apple.android.music.listennow.ListenNowEpoxyController r2 = r10.f44879d
                if (r0 == 0) goto L3d
                r0 = r3
                com.apple.android.music.mediaapi.models.Playlist r0 = (com.apple.android.music.mediaapi.models.Playlist) r0
                java.lang.String r0 = com.apple.android.music.listennow.ListenNowEpoxyController.access$getChinAccessibilitySubtitle(r2, r0)
                goto L41
            L3d:
                java.lang.String r0 = r3.getSubtitle()
            L41:
                r4.setContentDescription(r0)
                android.os.Bundle r6 = new android.os.Bundle
                r6.<init>()
                java.lang.String r0 = "KEY_ARTWORK_FLAVOR"
                com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor r4 = com.apple.android.music.mediaapi.models.internals.Artwork.EditorialFlavor.SUPER_HERO_TALL
                r6.putSerializable(r0, r4)
                java.lang.String r0 = "KEY_IS_LIVE_NOW"
                boolean r4 = r10.f44885k
                r6.putBoolean(r0, r4)
                com.apple.android.music.listennow.u r0 = new com.apple.android.music.listennow.u
                com.apple.android.music.common.S0 r4 = r10.l
                r5 = r13
                r0.<init>(r1, r2, r3, r4, r5, r6)
                androidx.constraintlayout.widget.ConstraintLayout r13 = r12.f69630Y
                r13.setOnClickListener(r0)
                com.apple.android.music.listennow.v r0 = new com.apple.android.music.listennow.v
                r0.<init>(r4, r3, r5, r6)
                r13.setOnLongClickListener(r0)
                com.apple.android.music.mediaapi.models.Recommendation r13 = r10.f44880e
                java.lang.String r7 = r13.getId()
                java.lang.String r6 = "PosterItem"
                r9 = 96
                android.view.View r4 = r12.f30564d
                r8 = 0
                N8.c$b r0 = com.apple.android.music.metrics.c.c(r3, r4, r5, r6, r7, r8, r9)
                java.lang.String r1 = r3.getExplanation()
                if (r1 != 0) goto L8d
                com.apple.android.music.mediaapi.models.internals.EditorialCard r1 = r10.f44881f
                if (r1 == 0) goto L8c
                java.lang.String r1 = r1.getExplanation()
                goto L8d
            L8c:
                r1 = r11
            L8d:
                r0.f13242j = r1
                java.lang.String r1 = r10.f44882g
                if (r1 != 0) goto L95
                java.lang.String r1 = r10.f44883h
            L95:
                r0.f13243k = r1
                com.apple.android.music.mediaapi.models.internals.EditorialVideo r10 = r10.f44884j
                if (r10 == 0) goto L9f
                java.lang.String r11 = r10.getHlsVideoUrl()
            L9f:
                if (r11 == 0) goto La3
                r10 = 1
                goto La4
            La3:
                r10 = 0
            La4:
                r0.l = r10
                N8.d r10 = r2.getImpressionLogger()
                if (r10 == 0) goto Lb7
                N8.c r11 = r0.a()
                java.lang.String r13 = r13.getId()
                r10.k(r11, r13)
            Lb7:
                java.lang.Integer r10 = java.lang.Integer.valueOf(r5)
                android.view.View r11 = r12.f30564d
                r12 = 2131363718(0x7f0a0786, float:1.8347253E38)
                r11.setTag(r12, r10)
            Lc3:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class D implements com.airbnb.epoxy.h0<com.apple.android.music.N0, com.airbnb.epoxy.AbstractC3235l.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f44886a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.Recommendation f44887b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.internals.EditorialCard f44888c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f44889d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f44890e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.listennow.ListenNowEpoxyController f44891f;

        public D(com.apple.android.music.mediaapi.models.MediaEntity r1, com.apple.android.music.mediaapi.models.Recommendation r2, com.apple.android.music.mediaapi.models.internals.EditorialCard r3, java.lang.String r4, java.lang.String r5, com.apple.android.music.listennow.ListenNowEpoxyController r6) {
                r0 = this;
                r0.<init>()
                r0.f44886a = r1
                r0.f44887b = r2
                r0.f44888c = r3
                r0.f44889d = r4
                r0.f44890e = r5
                r0.f44891f = r6
                return
        }

        @Override // com.airbnb.epoxy.h0
        public final void a(com.airbnb.epoxy.AbstractC3235l r15, com.airbnb.epoxy.AbstractC3235l.a r16, float r17, float r18, int r19, int r20) {
                r14 = this;
                r1 = r16
                r2 = r15
                com.apple.android.music.N0 r2 = (com.apple.android.music.N0) r2
                r2 = 0
                if (r1 == 0) goto Lb
                androidx.databinding.ViewDataBinding r1 = r1.f37500a
                goto Lc
            Lb:
                r1 = r2
            Lc:
                boolean r3 = r1 instanceof p338q8.Bb
                if (r3 == 0) goto L13
                q8.Bb r1 = (p338q8.Bb) r1
                goto L14
            L13:
                r1 = r2
            L14:
                if (r1 == 0) goto L101
                android.view.TextureView r3 = r1.f69643l0
                android.view.TextureView$SurfaceTextureListener r3 = r3.getSurfaceTextureListener()
                java.lang.String r4 = r1.f69647p0
                if (r4 == 0) goto L101
                boolean r4 = r3 instanceof Y7.d
                if (r4 == 0) goto L101
                r4 = 1120403456(0x42c80000, float:100.0)
                int r4 = (r18 > r4 ? 1 : (r18 == r4 ? 0 : -1))
                if (r4 != 0) goto L2b
                goto L30
            L2b:
                r4 = 0
                int r4 = (r18 > r4 ? 1 : (r18 == r4 ? 0 : -1))
                if (r4 != 0) goto L39
            L30:
                com.apple.android.music.listennow.ListenNowEpoxyController.access$getTAG$cp()
                r4 = r3
                Y7.d r4 = (Y7.d) r4
                r4.c()
            L39:
                r4 = 1114636288(0x42700000, float:60.0)
                int r5 = (r18 > r4 ? 1 : (r18 == r4 ? 0 : -1))
                com.apple.android.music.mediaapi.models.MediaEntity r6 = r14.f44886a
                com.apple.android.music.mediaapi.models.Recommendation r7 = r14.f44887b
                com.apple.android.music.listennow.ListenNowEpoxyController r8 = r14.f44891f
                r9 = 1120272384(0x42c60000, float:99.0)
                r10 = 1
                com.apple.android.music.mediaapi.models.internals.EditorialCard r11 = r14.f44888c
                java.lang.String r12 = r14.f44889d
                java.lang.String r0 = r14.f44890e
                if (r5 < 0) goto La6
                int r5 = (r17 > r9 ? 1 : (r17 == r9 ? 0 : -1))
                if (r5 < 0) goto La6
                r5 = r3
                Y7.d r5 = (Y7.d) r5
                boolean r13 = r5.c()
                if (r13 != 0) goto La6
                r5.b()
                java.lang.String r3 = r7.getId()
                java.lang.String r4 = "PosterItem"
                r5 = 96
                android.view.View r1 = r1.f30564d
                r9 = -1
                r13 = 0
                r15 = r1
                r18 = r3
                r17 = r4
                r20 = r5
                r14 = r6
                r16 = r9
                r19 = r13
                N8.c$b r1 = com.apple.android.music.metrics.c.c(r14, r15, r16, r17, r18, r19, r20)
                r5 = r14
                java.lang.String r3 = r5.getExplanation()
                if (r3 != 0) goto L88
                if (r11 == 0) goto L89
                java.lang.String r2 = r11.getExplanation()
                goto L89
            L88:
                r2 = r3
            L89:
                r1.f13242j = r2
                if (r12 != 0) goto L8e
                r12 = r0
            L8e:
                r1.f13243k = r12
                r1.l = r10
                r1.f13244m = r10
                N8.d r0 = r8.getImpressionLogger()
                if (r0 == 0) goto L101
                N8.c r1 = r1.a()
                java.lang.String r2 = r7.getId()
                r0.k(r1, r2)
                return
            La6:
                r5 = r6
                int r4 = (r18 > r4 ? 1 : (r18 == r4 ? 0 : -1))
                if (r4 < 0) goto Laf
                int r4 = (r17 > r9 ? 1 : (r17 == r9 ? 0 : -1))
                if (r4 >= 0) goto L101
            Laf:
                Y7.d r3 = (Y7.d) r3
                boolean r4 = r3.c()
                if (r4 == 0) goto L101
                r3.a()
                java.lang.String r3 = r7.getId()
                java.lang.String r4 = "PosterItem"
                r6 = 96
                android.view.View r1 = r1.f30564d
                r9 = -1
                r13 = 0
                r15 = r1
                r18 = r3
                r17 = r4
                r14 = r5
                r20 = r6
                r16 = r9
                r19 = r13
                N8.c$b r1 = com.apple.android.music.metrics.c.c(r14, r15, r16, r17, r18, r19, r20)
                java.lang.String r3 = r5.getExplanation()
                if (r3 != 0) goto Le3
                if (r11 == 0) goto Le4
                java.lang.String r2 = r11.getExplanation()
                goto Le4
            Le3:
                r2 = r3
            Le4:
                r1.f13242j = r2
                if (r12 != 0) goto Le9
                r12 = r0
            Le9:
                r1.f13243k = r12
                r1.l = r10
                r0 = 0
                r1.f13244m = r0
                N8.d r0 = r8.getImpressionLogger()
                if (r0 == 0) goto L101
                N8.c r1 = r1.a()
                java.lang.String r2 = r7.getId()
                r0.k(r1, r2)
            L101:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class E implements com.airbnb.epoxy.i0<com.apple.android.music.N0, com.airbnb.epoxy.AbstractC3235l.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.listennow.ListenNowEpoxyController f44892a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f44893b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.Recommendation f44894c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.internals.EditorialCard f44895d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f44896e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f44897f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.internals.EditorialVideo f44898g;

        public E(com.apple.android.music.listennow.ListenNowEpoxyController r1, com.apple.android.music.mediaapi.models.MediaEntity r2, com.apple.android.music.mediaapi.models.Recommendation r3, com.apple.android.music.mediaapi.models.internals.EditorialCard r4, java.lang.String r5, java.lang.String r6, com.apple.android.music.mediaapi.models.internals.EditorialVideo r7) {
                r0 = this;
                r0.<init>()
                r0.f44892a = r1
                r0.f44893b = r2
                r0.f44894c = r3
                r0.f44895d = r4
                r0.f44896e = r5
                r0.f44897f = r6
                r0.f44898g = r7
                return
        }

        @Override // com.airbnb.epoxy.i0
        public final void g(com.airbnb.epoxy.AbstractC3245w r12, com.airbnb.epoxy.AbstractC3235l.a r13, int r14) {
                r11 = this;
                r0 = 0
                r1 = 1
                com.apple.android.music.N0 r12 = (com.apple.android.music.N0) r12
                com.airbnb.epoxy.l$a r13 = (com.airbnb.epoxy.AbstractC3235l.a) r13
                r12 = 0
                if (r13 == 0) goto Lc
                androidx.databinding.ViewDataBinding r13 = r13.f37500a
                goto Ld
            Lc:
                r13 = r12
            Ld:
                boolean r2 = r13 instanceof p338q8.Bb
                if (r2 == 0) goto L14
                q8.Bb r13 = (p338q8.Bb) r13
                goto L15
            L14:
                r13 = r12
            L15:
                if (r13 == 0) goto Lde
                java.lang.String r2 = "explanation"
                com.apple.android.music.common.views.CustomTextView r3 = r13.f69634c0
                if (r14 == 0) goto Lcc
                if (r14 == r1) goto Lbb
                com.apple.android.music.listennow.ListenNowEpoxyController r2 = r11.f44892a
                com.apple.android.music.mediaapi.models.MediaEntity r3 = r11.f44893b
                com.apple.android.music.mediaapi.models.Recommendation r10 = r11.f44894c
                r4 = 5
                if (r14 == r4) goto L3b
                r11 = 6
                if (r14 == r11) goto L2d
                goto Lde
            L2d:
                N8.d r11 = r2.getImpressionLogger()
                if (r11 == 0) goto Lde
                java.lang.String r12 = r10.getId()
                r11.i(r3, r12)
                return
            L3b:
                Xa.b r14 = com.apple.android.music.listennow.ListenNowEpoxyController.access$getMSocialBadging$p(r2)
                r14.a(r3)
                N8.d r14 = r2.getImpressionLogger()
                if (r14 == 0) goto L51
                java.lang.String r4 = r10.getId()
                N8.c r14 = r14.d(r3, r4)
                goto L52
            L51:
                r14 = r12
            L52:
                if (r14 != 0) goto Lb7
                r14 = 2131363718(0x7f0a0786, float:1.8347253E38)
                android.view.View r4 = r13.f30564d
                java.lang.Object r14 = r4.getTag(r14)
                boolean r4 = r14 instanceof java.lang.Integer
                if (r4 == 0) goto L64
                java.lang.Integer r14 = (java.lang.Integer) r14
                goto L65
            L64:
                r14 = r12
            L65:
                if (r14 == 0) goto L6d
                int r14 = r14.intValue()
            L6b:
                r5 = r14
                goto L6f
            L6d:
                r14 = -1
                goto L6b
            L6f:
                java.lang.String r7 = r10.getId()
                java.lang.String r6 = "PosterItem"
                r9 = 96
                android.view.View r4 = r13.f30564d
                r8 = 0
                N8.c$b r13 = com.apple.android.music.metrics.c.c(r3, r4, r5, r6, r7, r8, r9)
                java.lang.String r14 = r3.getExplanation()
                if (r14 != 0) goto L8e
                com.apple.android.music.mediaapi.models.internals.EditorialCard r14 = r11.f44895d
                if (r14 == 0) goto L8d
                java.lang.String r14 = r14.getExplanation()
                goto L8e
            L8d:
                r14 = r12
            L8e:
                r13.f13242j = r14
                java.lang.String r14 = r11.f44896e
                if (r14 != 0) goto L96
                java.lang.String r14 = r11.f44897f
            L96:
                r13.f13243k = r14
                com.apple.android.music.mediaapi.models.internals.EditorialVideo r11 = r11.f44898g
                if (r11 == 0) goto La0
                java.lang.String r12 = r11.getHlsVideoUrl()
            La0:
                if (r12 == 0) goto La3
                r0 = r1
            La3:
                r13.l = r0
                N8.d r11 = r2.getImpressionLogger()
                if (r11 == 0) goto Lde
                N8.c r12 = r13.a()
                java.lang.String r13 = r10.getId()
                r11.k(r12, r13)
                return
            Lb7:
                r14.a()
                return
            Lbb:
                kotlin.jvm.internal.l.f(r3, r2)
                int r11 = r3.getVisibility()
                if (r11 != 0) goto Lde
                android.view.View[] r11 = new android.view.View[r1]
                r11[r0] = r3
                com.apple.android.music.player.f1.e(r11)
                return
            Lcc:
                kotlin.jvm.internal.l.f(r3, r2)
                int r11 = r3.getVisibility()
                if (r11 != 0) goto Lde
                android.graphics.PorterDuff$Mode r11 = android.graphics.PorterDuff.Mode.ADD
                android.view.View[] r11 = new android.view.View[r1]
                r11[r0] = r3
                com.apple.android.music.player.f1.k(r11)
            Lde:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class F extends p054c8.a {

        /* JADX INFO: renamed from: X, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.listennow.ListenNowEpoxyController f44899X;

        public F(com.apple.android.music.listennow.ListenNowEpoxyController r1) {
                r0 = this;
                r0.f44899X = r1
                r0.<init>()
                return
        }

        @Override // com.airbnb.epoxy.AbstractC3245w
        public final void u(com.apple.android.music.common.recyclerview.AbsolutePeekCarousel r2) {
                r1 = this;
                com.apple.android.music.common.recyclerview.AbsolutePeekCarousel r2 = (com.apple.android.music.common.recyclerview.AbsolutePeekCarousel) r2
                java.lang.String r0 = "view"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.android.music.listennow.ListenNowEpoxyController r1 = r1.f44899X
                N8.d r0 = r1.getImpressionLogger()
                if (r0 == 0) goto L13
                r0.a(r2)
                return
            L13:
                java.util.Set r1 = com.apple.android.music.listennow.ListenNowEpoxyController.access$getMImpressionRecyclerViews(r1)
                r1.add(r2)
                return
        }

        @Override // com.airbnb.epoxy.AbstractC3245w
        public final void v(com.apple.android.music.common.recyclerview.AbsolutePeekCarousel r2) {
                r1 = this;
                com.apple.android.music.common.recyclerview.AbsolutePeekCarousel r2 = (com.apple.android.music.common.recyclerview.AbsolutePeekCarousel) r2
                java.lang.String r0 = "view"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.android.music.listennow.ListenNowEpoxyController r1 = r1.f44899X
                N8.d r0 = r1.getImpressionLogger()
                if (r0 == 0) goto L13
                r0.m(r2)
                return
            L13:
                java.util.Set r1 = com.apple.android.music.listennow.ListenNowEpoxyController.access$getMImpressionRecyclerViews(r1)
                r1.remove(r2)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class G implements com.apple.android.music.common.R0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.listennow.ListenNowEpoxyController f44900a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.Recommendation f44901b;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a implements com.airbnb.epoxy.c0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.listennow.ListenNowEpoxyController f44902a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.mediaapi.models.Recommendation f44903b;

            public a(com.apple.android.music.listennow.ListenNowEpoxyController r1, com.apple.android.music.mediaapi.models.Recommendation r2) {
                    r0 = this;
                    r0.<init>()
                    r0.f44902a = r1
                    r0.f44903b = r2
                    return
            }

            @Override // com.airbnb.epoxy.c0
            public final void a(com.airbnb.epoxy.C3238o r2) {
                    r1 = this;
                    java.lang.String r0 = "result"
                    kotlin.jvm.internal.l.g(r2, r0)
                    com.apple.android.music.listennow.ListenNowEpoxyController r2 = r1.f44902a
                    r2.removeModelBuildListener(r1)
                    com.apple.android.music.mediaapi.models.Recommendation r1 = r1.f44903b
                    java.lang.String r1 = r1.getId()
                    if (r1 == 0) goto L1c
                    com.apple.android.music.listennow.ListenNowEpoxyController.access$getTAG$cp()
                    java.util.Set r2 = com.apple.android.music.listennow.ListenNowEpoxyController.access$getMRecommendationsToRefresh(r2)
                    r2.add(r1)
                L1c:
                    return
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class b implements com.airbnb.epoxy.c0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.listennow.ListenNowEpoxyController f44904a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.mediaapi.models.Recommendation f44905b;

            public b(com.apple.android.music.listennow.ListenNowEpoxyController r1, com.apple.android.music.mediaapi.models.Recommendation r2) {
                    r0 = this;
                    r0.<init>()
                    r0.f44904a = r1
                    r0.f44905b = r2
                    return
            }

            @Override // com.airbnb.epoxy.c0
            public final void a(com.airbnb.epoxy.C3238o r2) {
                    r1 = this;
                    java.lang.String r0 = "result"
                    kotlin.jvm.internal.l.g(r2, r0)
                    com.apple.android.music.listennow.ListenNowEpoxyController r2 = r1.f44904a
                    r2.removeModelBuildListener(r1)
                    com.apple.android.music.mediaapi.models.Recommendation r1 = r1.f44905b
                    java.lang.String r1 = r1.getId()
                    if (r1 == 0) goto L1c
                    com.apple.android.music.listennow.ListenNowEpoxyController.access$getTAG$cp()
                    java.util.Set r2 = com.apple.android.music.listennow.ListenNowEpoxyController.access$getMRecommendationsToRefresh(r2)
                    r2.add(r1)
                L1c:
                    return
            }
        }

        public G(com.apple.android.music.listennow.ListenNowEpoxyController r1, com.apple.android.music.mediaapi.models.Recommendation r2) {
                r0 = this;
                r0.<init>()
                r0.f44900a = r1
                r0.f44901b = r2
                return
        }

        @Override // com.apple.android.music.common.R0.a
        public final com.apple.android.music.player.fragment.PlayerMainFragment.l c() {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.common.R0.a
        public final void k(int r10, com.apple.android.music.model.CollectionItemView r11) {
                r9 = this;
                r0 = 0
                if (r11 == 0) goto Lc
                int r1 = r11.getContentType()
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                goto Ld
            Lc:
                r1 = r0
            Ld:
                if (r1 != 0) goto L11
                goto Lc6
            L11:
                int r1 = r1.intValue()
                r2 = 37
                if (r1 != r2) goto Lc6
                com.apple.android.music.listennow.ListenNowEpoxyController r1 = r9.f44900a
                Xa.c r2 = com.apple.android.music.listennow.ListenNowEpoxyController.access$getMSocialHelper(r1)
                java.lang.String r3 = r11.getId()
                r2.getClass()
                java.lang.String r2 = "removeRecommendedFriend"
                Mh.a r2 = Xa.c.f(r3, r2)
                A.b r3 = new A.b
                r3.<init>()
                com.apple.android.music.common.D0 r4 = new com.apple.android.music.common.D0
                java.lang.String r5 = com.apple.android.music.listennow.ListenNowEpoxyController.access$getTAG$cp()
                r5.getClass()
                r4.<init>()
                com.apple.android.music.common.D0$a r4 = r4.a()
                r2.j(r3, r4)
                com.apple.android.music.mediaapi.models.Recommendation r9 = r9.f44901b
                java.util.Map r2 = r9.getRelationships()
                r3 = 0
                if (r2 == 0) goto Lac
                java.lang.String r4 = "contents"
                java.lang.Object r2 = r2.get(r4)
                com.apple.android.music.mediaapi.models.internals.Relationship r2 = (com.apple.android.music.mediaapi.models.internals.Relationship) r2
                if (r2 == 0) goto Lac
                com.apple.android.music.mediaapi.models.MediaEntity[] r2 = r2.getEntities()
                if (r2 == 0) goto Lac
                int r4 = r2.length
            L5e:
                if (r10 >= r4) goto Lac
                r5 = r2[r10]
                boolean r6 = r5 instanceof com.apple.android.music.mediaapi.models.SocialProfile
                if (r6 == 0) goto L69
                com.apple.android.music.mediaapi.models.SocialProfile r5 = (com.apple.android.music.mediaapi.models.SocialProfile) r5
                goto L6a
            L69:
                r5 = r0
            L6a:
                if (r5 == 0) goto La6
                java.lang.String r6 = r5.getId()
                if (r6 == 0) goto La6
                java.lang.String r7 = r11.getId()
                boolean r6 = r6.equals(r7)
                r7 = 1
                if (r6 != r7) goto La6
                java.util.Set r3 = com.apple.android.music.listennow.ListenNowEpoxyController.access$getMRemovedRecommendedFriendIds(r1)
                java.lang.String r6 = r11.getId()
                java.lang.String r8 = "getId(...)"
                kotlin.jvm.internal.l.f(r6, r8)
                r3.add(r6)
                com.apple.android.music.listennow.ListenNowEpoxyController.access$getTAG$cp()
                r5.getTitle()
                r5.getSubtitle()
                com.apple.android.music.listennow.ListenNowViewModel r3 = com.apple.android.music.listennow.ListenNowEpoxyController.access$getMViewModel$p(r1)
                r3.notifyRecommendationsUpdated()
                com.apple.android.music.listennow.ListenNowEpoxyController$G$a r3 = new com.apple.android.music.listennow.ListenNowEpoxyController$G$a
                r3.<init>(r1, r9)
                r1.addModelBuildListener(r3)
                r3 = r7
            La6:
                if (r3 == 0) goto La9
                goto Lac
            La9:
                int r10 = r10 + 1
                goto L5e
            Lac:
                if (r3 != 0) goto Lc5
                com.apple.android.music.listennow.ListenNowEpoxyController.access$getTAG$cp()
                r11.getTitle()
                r11.getId()
                r9.getTitle()
                r9.getId()
                java.lang.Throwable r9 = new java.lang.Throwable
                r9.<init>()
                r9.fillInStackTrace()
            Lc5:
                return
            Lc6:
                com.apple.android.music.listennow.ListenNowEpoxyController.access$getTAG$cp()
                java.lang.Throwable r9 = new java.lang.Throwable
                r9.<init>()
                r9.fillInStackTrace()
                return
        }

        @Override // com.apple.android.music.common.R0.a
        public final void o(int r9, com.apple.android.music.model.CollectionItemView r10) {
                r8 = this;
                r0 = 0
                if (r10 == 0) goto Lc
                int r1 = r10.getContentType()
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                goto Ld
            Lc:
                r1 = r0
            Ld:
                if (r1 != 0) goto L11
                goto L9b
            L11:
                int r1 = r1.intValue()
                r2 = 37
                if (r1 != r2) goto L9b
                com.apple.android.music.mediaapi.models.Recommendation r1 = r8.f44901b
                java.util.Map r2 = r1.getRelationships()
                r3 = 0
                if (r2 == 0) goto L81
                java.lang.String r4 = "contents"
                java.lang.Object r2 = r2.get(r4)
                com.apple.android.music.mediaapi.models.internals.Relationship r2 = (com.apple.android.music.mediaapi.models.internals.Relationship) r2
                if (r2 == 0) goto L81
                com.apple.android.music.mediaapi.models.MediaEntity[] r2 = r2.getEntities()
                if (r2 == 0) goto L81
                int r4 = r2.length
            L33:
                if (r9 >= r4) goto L81
                r5 = r2[r9]
                boolean r6 = r5 instanceof com.apple.android.music.mediaapi.models.SocialProfile
                if (r6 == 0) goto L3e
                com.apple.android.music.mediaapi.models.SocialProfile r5 = (com.apple.android.music.mediaapi.models.SocialProfile) r5
                goto L3f
            L3e:
                r5 = r0
            L3f:
                if (r5 == 0) goto L7b
                java.lang.String r6 = r5.getId()
                if (r6 == 0) goto L7b
                java.lang.String r7 = r10.getId()
                boolean r6 = r6.equals(r7)
                r7 = 1
                if (r6 != r7) goto L7b
                com.apple.android.music.model.SocialProfileStatus r3 = r10.getSocialProfileFollowStatus()
                r5.setSocialProfileFollowStatus(r3)
                com.apple.android.music.listennow.ListenNowEpoxyController.access$getTAG$cp()
                r5.getTitle()
                r5.getSubtitle()
                com.apple.android.music.model.SocialProfileStatus r3 = r5.getSocialProfileFollowStatus()
                java.util.Objects.toString(r3)
                com.apple.android.music.listennow.ListenNowEpoxyController r3 = r8.f44900a
                com.apple.android.music.listennow.ListenNowViewModel r5 = com.apple.android.music.listennow.ListenNowEpoxyController.access$getMViewModel$p(r3)
                r5.notifyRecommendationsUpdated()
                com.apple.android.music.listennow.ListenNowEpoxyController$G$b r5 = new com.apple.android.music.listennow.ListenNowEpoxyController$G$b
                r5.<init>(r3, r1)
                r3.addModelBuildListener(r5)
                r3 = r7
            L7b:
                if (r3 == 0) goto L7e
                goto L81
            L7e:
                int r9 = r9 + 1
                goto L33
            L81:
                if (r3 != 0) goto L9a
                com.apple.android.music.listennow.ListenNowEpoxyController.access$getTAG$cp()
                r10.getTitle()
                r10.getId()
                r1.getTitle()
                r1.getId()
                java.lang.Throwable r8 = new java.lang.Throwable
                r8.<init>()
                r8.fillInStackTrace()
            L9a:
                return
            L9b:
                com.apple.android.music.listennow.ListenNowEpoxyController.access$getTAG$cp()
                java.lang.Throwable r8 = new java.lang.Throwable
                r8.<init>()
                r8.fillInStackTrace()
                return
        }

        @Override // com.apple.android.music.common.R0.a
        public final boolean r() {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.common.R0.a
        public final boolean v() {
                r0 = this;
                r0 = 0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class H implements com.airbnb.epoxy.b0<p054c8.a, com.apple.android.music.common.recyclerview.AbsolutePeekCarousel> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.listennow.ListenNowEpoxyController f44906a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.Recommendation f44907b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f44908c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ N8.c.b f44909d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ p054c8.b f44910e;

        public H(com.apple.android.music.listennow.ListenNowEpoxyController r1, com.apple.android.music.mediaapi.models.Recommendation r2, int r3, N8.c.b r4, p054c8.b r5) {
                r0 = this;
                r0.<init>()
                r0.f44906a = r1
                r0.f44907b = r2
                r0.f44908c = r3
                r0.f44909d = r4
                r0.f44910e = r5
                return
        }

        @Override // com.airbnb.epoxy.b0
        public final void onModelBound(com.airbnb.epoxy.AbstractC3245w r1, com.apple.android.music.common.recyclerview.AbsolutePeekCarousel r2, int r3) {
                r0 = this;
                c8.a r1 = (p054c8.a) r1
                com.apple.android.music.common.recyclerview.AbsolutePeekCarousel r2 = (com.apple.android.music.common.recyclerview.AbsolutePeekCarousel) r2
                if (r2 == 0) goto Le
                c8.b r1 = r0.f44910e
                r1.c(r2)
                r1.a(r2)
            Le:
                com.apple.android.music.listennow.ListenNowEpoxyController r1 = r0.f44906a
                com.apple.android.music.mediaapi.models.Recommendation r2 = r0.f44907b
                int r3 = r0.f44908c
                N8.c$b r0 = r0.f44909d
                com.apple.android.music.listennow.ListenNowEpoxyController.access$logRecommendationImpression(r1, r2, r3, r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class I implements com.airbnb.epoxy.g0<p054c8.a, com.apple.android.music.common.recyclerview.AbsolutePeekCarousel> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p054c8.b f44911a;

        public I(p054c8.b r1) {
                r0 = this;
                r0.<init>()
                r0.f44911a = r1
                return
        }

        @Override // com.airbnb.epoxy.g0
        public final void d(com.airbnb.epoxy.AbstractC3245w r1, com.apple.android.music.common.recyclerview.AbsolutePeekCarousel r2) {
                r0 = this;
                c8.a r1 = (p054c8.a) r1
                com.apple.android.music.common.recyclerview.AbsolutePeekCarousel r2 = (com.apple.android.music.common.recyclerview.AbsolutePeekCarousel) r2
                if (r2 == 0) goto Lb
                c8.b r0 = r0.f44911a
                r0.c(r2)
            Lb:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class J implements com.airbnb.epoxy.i0<p054c8.a, com.apple.android.music.common.recyclerview.AbsolutePeekCarousel> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.listennow.ListenNowEpoxyController f44912a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.Recommendation f44913b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f44914c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ N8.c.b f44915d;

        public J(com.apple.android.music.listennow.ListenNowEpoxyController r1, com.apple.android.music.mediaapi.models.Recommendation r2, int r3, N8.c.b r4) {
                r0 = this;
                r0.<init>()
                r0.f44912a = r1
                r0.f44913b = r2
                r0.f44914c = r3
                r0.f44915d = r4
                return
        }

        @Override // com.airbnb.epoxy.i0
        public final void g(com.airbnb.epoxy.AbstractC3245w r1, com.apple.android.music.common.recyclerview.AbsolutePeekCarousel r2, int r3) {
                r0 = this;
                c8.a r1 = (p054c8.a) r1
                com.apple.android.music.common.recyclerview.AbsolutePeekCarousel r2 = (com.apple.android.music.common.recyclerview.AbsolutePeekCarousel) r2
                if (r3 != 0) goto L11
                com.apple.android.music.listennow.ListenNowEpoxyController r1 = r0.f44912a
                com.apple.android.music.mediaapi.models.Recommendation r2 = r0.f44913b
                int r3 = r0.f44914c
                N8.c$b r0 = r0.f44915d
                com.apple.android.music.listennow.ListenNowEpoxyController.access$logRecommendationImpression(r1, r2, r3, r0)
            L11:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class K implements com.airbnb.epoxy.b0<com.apple.android.music.B1, com.airbnb.epoxy.AbstractC3235l.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f44916a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.Recommendation f44917b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.listennow.ListenNowEpoxyController f44918c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.S0 f44919d;

        public K(com.apple.android.music.mediaapi.models.MediaEntity r1, com.apple.android.music.mediaapi.models.Recommendation r2, com.apple.android.music.listennow.ListenNowEpoxyController r3, com.apple.android.music.common.S0 r4) {
                r0 = this;
                r0.<init>()
                r0.f44916a = r1
                r0.f44917b = r2
                r0.f44918c = r3
                r0.f44919d = r4
                return
        }

        @Override // com.airbnb.epoxy.b0
        public final void onModelBound(com.airbnb.epoxy.AbstractC3245w r9, com.airbnb.epoxy.AbstractC3235l.a r10, int r11) {
                r8 = this;
                com.apple.android.music.B1 r9 = (com.apple.android.music.B1) r9
                com.airbnb.epoxy.l$a r10 = (com.airbnb.epoxy.AbstractC3235l.a) r10
                r9 = 0
                if (r10 == 0) goto La
                androidx.databinding.ViewDataBinding r10 = r10.f37500a
                goto Lb
            La:
                r10 = r9
            Lb:
                boolean r0 = r10 instanceof p338q8.AbstractC5814af
                if (r0 == 0) goto L12
                r9 = r10
                q8.af r9 = (p338q8.AbstractC5814af) r9
            L12:
                if (r9 == 0) goto L7c
                com.apple.android.music.listennow.w r10 = new com.apple.android.music.listennow.w
                r10.<init>(r9)
                com.apple.android.music.common.views.CustomTextView r0 = r9.f71865e0
                r0.post(r10)
                com.apple.android.music.listennow.x r10 = new com.apple.android.music.listennow.x
                com.apple.android.music.common.S0 r0 = r8.f44919d
                com.apple.android.music.mediaapi.models.MediaEntity r1 = r8.f44916a
                r10.<init>(r0, r1, r11)
                com.apple.android.music.common.CustomImageView r2 = r9.f71860Z
                r2.setOnClickListener(r10)
                com.apple.android.music.listennow.y r10 = new com.apple.android.music.listennow.y
                r2 = 0
                r10.<init>(r11, r2, r0, r1)
                com.apple.android.music.common.views.Monogram r2 = r9.f71861a0
                r2.setOnClickListener(r10)
                com.apple.android.music.listennow.z r10 = new com.apple.android.music.listennow.z
                r10.<init>(r0, r1, r11)
                com.apple.android.music.common.views.CustomTextToggleButton r2 = r9.f71859Y
                r2.setOnClickListener(r10)
                com.apple.android.music.listennow.A r10 = new com.apple.android.music.listennow.A
                r10.<init>(r0, r1, r11)
                android.widget.ImageView r0 = r9.f71858X
                r0.setOnClickListener(r10)
                com.apple.android.music.mediaapi.models.Recommendation r10 = r8.f44917b
                java.lang.String r5 = r10.getId()
                java.lang.String r4 = "ShelfItem"
                r7 = 96
                android.view.View r2 = r9.f30564d
                r6 = 0
                r3 = r11
                N8.c$b r11 = com.apple.android.music.metrics.c.c(r1, r2, r3, r4, r5, r6, r7)
                com.apple.android.music.listennow.ListenNowEpoxyController r8 = r8.f44918c
                N8.d r8 = r8.getImpressionLogger()
                if (r8 == 0) goto L70
                N8.c r11 = r11.a()
                java.lang.String r10 = r10.getId()
                r8.k(r11, r10)
            L70:
                java.lang.Integer r8 = java.lang.Integer.valueOf(r3)
                android.view.View r9 = r9.f30564d
                r10 = 2131363718(0x7f0a0786, float:1.8347253E38)
                r9.setTag(r10, r8)
            L7c:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class L implements com.airbnb.epoxy.i0<com.apple.android.music.B1, com.airbnb.epoxy.AbstractC3235l.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f44920a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.listennow.ListenNowEpoxyController f44921b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.Recommendation f44922c;

        public L(com.apple.android.music.mediaapi.models.MediaEntity r1, com.apple.android.music.listennow.ListenNowEpoxyController r2, com.apple.android.music.mediaapi.models.Recommendation r3) {
                r0 = this;
                r0.<init>()
                r0.f44920a = r1
                r0.f44921b = r2
                r0.f44922c = r3
                return
        }

        @Override // com.airbnb.epoxy.i0
        public final void g(com.airbnb.epoxy.AbstractC3245w r9, com.airbnb.epoxy.AbstractC3235l.a r10, int r11) {
                r8 = this;
                com.apple.android.music.B1 r9 = (com.apple.android.music.B1) r9
                com.airbnb.epoxy.l$a r10 = (com.airbnb.epoxy.AbstractC3235l.a) r10
                r9 = 0
                if (r10 == 0) goto La
                androidx.databinding.ViewDataBinding r10 = r10.f37500a
                goto Lb
            La:
                r10 = r9
            Lb:
                boolean r0 = r10 instanceof p338q8.AbstractC5814af
                if (r0 == 0) goto L12
                q8.af r10 = (p338q8.AbstractC5814af) r10
                goto L13
            L12:
                r10 = r9
            L13:
                if (r10 == 0) goto L89
                com.apple.android.music.listennow.ListenNowEpoxyController.access$getTAG$cp()
                com.apple.android.music.mediaapi.models.MediaEntity r0 = r8.f44920a
                r0.getTitle()
                r0.getId()
                com.apple.android.music.listennow.ListenNowEpoxyController r7 = r8.f44921b
                com.apple.android.music.mediaapi.models.Recommendation r8 = r8.f44922c
                r1 = 5
                if (r11 == r1) goto L39
                r9 = 6
                if (r11 == r9) goto L2b
                goto L89
            L2b:
                N8.d r9 = r7.getImpressionLogger()
                if (r9 == 0) goto L89
                java.lang.String r8 = r8.getId()
                r9.i(r0, r8)
                return
            L39:
                N8.d r11 = r7.getImpressionLogger()
                if (r11 == 0) goto L48
                java.lang.String r1 = r8.getId()
                N8.c r11 = r11.d(r0, r1)
                goto L49
            L48:
                r11 = r9
            L49:
                if (r11 != 0) goto L86
                r11 = 2131363718(0x7f0a0786, float:1.8347253E38)
                android.view.View r1 = r10.f30564d
                java.lang.Object r11 = r1.getTag(r11)
                boolean r1 = r11 instanceof java.lang.Integer
                if (r1 == 0) goto L5b
                r9 = r11
                java.lang.Integer r9 = (java.lang.Integer) r9
            L5b:
                if (r9 == 0) goto L63
                int r9 = r9.intValue()
            L61:
                r2 = r9
                goto L65
            L63:
                r9 = -1
                goto L61
            L65:
                java.lang.String r4 = r8.getId()
                java.lang.String r3 = "ShelfItem"
                r6 = 96
                android.view.View r1 = r10.f30564d
                r5 = 0
                N8.c$b r9 = com.apple.android.music.metrics.c.c(r0, r1, r2, r3, r4, r5, r6)
                N8.d r10 = r7.getImpressionLogger()
                if (r10 == 0) goto L89
                N8.c r9 = r9.a()
                java.lang.String r8 = r8.getId()
                r10.k(r9, r8)
                return
            L86:
                r11.a()
            L89:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class M extends p054c8.a {

        /* JADX INFO: renamed from: X, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.listennow.ListenNowEpoxyController f44923X;

        public M(com.apple.android.music.listennow.ListenNowEpoxyController r1) {
                r0 = this;
                r0.f44923X = r1
                r0.<init>()
                return
        }

        @Override // com.airbnb.epoxy.AbstractC3245w
        public final void u(com.apple.android.music.common.recyclerview.AbsolutePeekCarousel r2) {
                r1 = this;
                com.apple.android.music.common.recyclerview.AbsolutePeekCarousel r2 = (com.apple.android.music.common.recyclerview.AbsolutePeekCarousel) r2
                java.lang.String r0 = "view"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.android.music.listennow.ListenNowEpoxyController r1 = r1.f44923X
                N8.d r0 = r1.getImpressionLogger()
                if (r0 == 0) goto L13
                r0.a(r2)
                return
            L13:
                java.util.Set r1 = com.apple.android.music.listennow.ListenNowEpoxyController.access$getMImpressionRecyclerViews(r1)
                r1.add(r2)
                return
        }

        @Override // com.airbnb.epoxy.AbstractC3245w
        public final void v(com.apple.android.music.common.recyclerview.AbsolutePeekCarousel r2) {
                r1 = this;
                com.apple.android.music.common.recyclerview.AbsolutePeekCarousel r2 = (com.apple.android.music.common.recyclerview.AbsolutePeekCarousel) r2
                java.lang.String r0 = "view"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.android.music.listennow.ListenNowEpoxyController r1 = r1.f44923X
                N8.d r0 = r1.getImpressionLogger()
                if (r0 == 0) goto L13
                r0.m(r2)
                return
            L13:
                java.util.Set r1 = com.apple.android.music.listennow.ListenNowEpoxyController.access$getMImpressionRecyclerViews(r1)
                r1.remove(r2)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class N implements com.airbnb.epoxy.b0<com.apple.android.music.y1, com.airbnb.epoxy.AbstractC3235l.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f44924a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.Recommendation f44925b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.listennow.ListenNowEpoxyController f44926c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.S0 f44927d;

        public N(com.apple.android.music.mediaapi.models.MediaEntity r1, com.apple.android.music.mediaapi.models.Recommendation r2, com.apple.android.music.listennow.ListenNowEpoxyController r3, com.apple.android.music.common.S0 r4) {
                r0 = this;
                r0.<init>()
                r0.f44924a = r1
                r0.f44925b = r2
                r0.f44926c = r3
                r0.f44927d = r4
                return
        }

        @Override // com.airbnb.epoxy.b0
        public final void onModelBound(com.airbnb.epoxy.AbstractC3245w r9, com.airbnb.epoxy.AbstractC3235l.a r10, int r11) {
                r8 = this;
                com.apple.android.music.y1 r9 = (com.apple.android.music.y1) r9
                com.airbnb.epoxy.l$a r10 = (com.airbnb.epoxy.AbstractC3235l.a) r10
                r9 = 0
                if (r10 == 0) goto La
                androidx.databinding.ViewDataBinding r10 = r10.f37500a
                goto Lb
            La:
                r10 = r9
            Lb:
                boolean r0 = r10 instanceof p338q8.Se
                if (r0 == 0) goto L12
                r9 = r10
                q8.Se r9 = (p338q8.Se) r9
            L12:
                if (r9 == 0) goto L60
                X8.i r0 = new X8.i
                com.apple.android.music.mediaapi.models.MediaEntity r1 = r8.f44924a
                com.apple.android.music.mediaapi.models.Recommendation r4 = r8.f44925b
                r2 = r1
                com.apple.android.music.common.S0 r1 = r8.f44927d
                r5 = 1
                r3 = r11
                r0.<init>(r1, r2, r3, r4, r5)
                r10 = r4
                androidx.constraintlayout.widget.ConstraintLayout r11 = r9.f71124b0
                r11.setOnClickListener(r0)
                com.apple.android.music.listennow.B r0 = new com.apple.android.music.listennow.B
                r4 = 0
                r0.<init>(r3, r4, r1, r2)
                r11.setOnLongClickListener(r0)
                java.lang.String r5 = r10.getId()
                java.lang.String r4 = "ShelfItem"
                r7 = 96
                r1 = r2
                android.view.View r2 = r9.f30564d
                r6 = 0
                N8.c$b r11 = com.apple.android.music.metrics.c.c(r1, r2, r3, r4, r5, r6, r7)
                com.apple.android.music.listennow.ListenNowEpoxyController r8 = r8.f44926c
                N8.d r8 = r8.getImpressionLogger()
                if (r8 == 0) goto L54
                N8.c r11 = r11.a()
                java.lang.String r10 = r10.getId()
                r8.k(r11, r10)
            L54:
                java.lang.Integer r8 = java.lang.Integer.valueOf(r3)
                android.view.View r9 = r9.f30564d
                r10 = 2131363718(0x7f0a0786, float:1.8347253E38)
                r9.setTag(r10, r8)
            L60:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class O implements com.airbnb.epoxy.g0<com.apple.android.music.y1, com.airbnb.epoxy.AbstractC3235l.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.listennow.ListenNowEpoxyController f44928a;

        public O(com.apple.android.music.listennow.ListenNowEpoxyController r1) {
                r0 = this;
                r0.<init>()
                r0.f44928a = r1
                return
        }

        @Override // com.airbnb.epoxy.g0
        public final void d(com.airbnb.epoxy.AbstractC3245w r2, com.airbnb.epoxy.AbstractC3235l.a r3) {
                r1 = this;
                com.apple.android.music.y1 r2 = (com.apple.android.music.y1) r2
                com.airbnb.epoxy.l$a r3 = (com.airbnb.epoxy.AbstractC3235l.a) r3
                r2 = 0
                if (r3 == 0) goto La
                androidx.databinding.ViewDataBinding r3 = r3.f37500a
                goto Lb
            La:
                r3 = r2
            Lb:
                boolean r0 = r3 instanceof p338q8.Se
                if (r0 == 0) goto L12
                r2 = r3
                q8.Se r2 = (p338q8.Se) r2
            L12:
                if (r2 == 0) goto L33
                androidx.constraintlayout.widget.ConstraintLayout r3 = r2.f71124b0
                android.view.ViewGroup$LayoutParams r3 = r3.getLayoutParams()
                com.apple.android.music.listennow.ListenNowEpoxyController r1 = r1.f44928a
                android.content.Context r1 = com.apple.android.music.listennow.ListenNowEpoxyController.access$getMCtx$p(r1)
                android.content.res.Resources r1 = r1.getResources()
                r0 = 2131427343(0x7f0b000f, float:1.84763E38)
                int r1 = r1.getInteger(r0)
                r3.height = r1
                com.apple.android.music.common.views.CustomTextView r1 = r2.f71123a0
                r2 = 0
                r1.setVisibility(r2)
            L33:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class P implements com.airbnb.epoxy.i0<com.apple.android.music.y1, com.airbnb.epoxy.AbstractC3235l.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f44929a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.listennow.ListenNowEpoxyController f44930b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.Recommendation f44931c;

        public P(com.apple.android.music.mediaapi.models.MediaEntity r1, com.apple.android.music.listennow.ListenNowEpoxyController r2, com.apple.android.music.mediaapi.models.Recommendation r3) {
                r0 = this;
                r0.<init>()
                r0.f44929a = r1
                r0.f44930b = r2
                r0.f44931c = r3
                return
        }

        @Override // com.airbnb.epoxy.i0
        public final void g(com.airbnb.epoxy.AbstractC3245w r9, com.airbnb.epoxy.AbstractC3235l.a r10, int r11) {
                r8 = this;
                com.apple.android.music.y1 r9 = (com.apple.android.music.y1) r9
                com.airbnb.epoxy.l$a r10 = (com.airbnb.epoxy.AbstractC3235l.a) r10
                r9 = 0
                if (r10 == 0) goto La
                androidx.databinding.ViewDataBinding r10 = r10.f37500a
                goto Lb
            La:
                r10 = r9
            Lb:
                boolean r0 = r10 instanceof p338q8.Se
                if (r0 == 0) goto L12
                q8.Se r10 = (p338q8.Se) r10
                goto L13
            L12:
                r10 = r9
            L13:
                if (r10 == 0) goto L90
                com.apple.android.music.listennow.ListenNowEpoxyController.access$getTAG$cp()
                com.apple.android.music.mediaapi.models.MediaEntity r0 = r8.f44929a
                r0.getTitle()
                r0.getId()
                com.apple.android.music.listennow.ListenNowEpoxyController r7 = r8.f44930b
                com.apple.android.music.mediaapi.models.Recommendation r8 = r8.f44931c
                r1 = 5
                if (r11 == r1) goto L39
                r9 = 6
                if (r11 == r9) goto L2b
                goto L90
            L2b:
                N8.d r9 = r7.getImpressionLogger()
                if (r9 == 0) goto L90
                java.lang.String r8 = r8.getId()
                r9.i(r0, r8)
                return
            L39:
                Xa.b r11 = com.apple.android.music.listennow.ListenNowEpoxyController.access$getMSocialBadging$p(r7)
                r11.a(r0)
                N8.d r11 = r7.getImpressionLogger()
                if (r11 == 0) goto L4f
                java.lang.String r1 = r8.getId()
                N8.c r11 = r11.d(r0, r1)
                goto L50
            L4f:
                r11 = r9
            L50:
                if (r11 != 0) goto L8d
                r11 = 2131363718(0x7f0a0786, float:1.8347253E38)
                android.view.View r1 = r10.f30564d
                java.lang.Object r11 = r1.getTag(r11)
                boolean r1 = r11 instanceof java.lang.Integer
                if (r1 == 0) goto L62
                r9 = r11
                java.lang.Integer r9 = (java.lang.Integer) r9
            L62:
                if (r9 == 0) goto L6a
                int r9 = r9.intValue()
            L68:
                r2 = r9
                goto L6c
            L6a:
                r9 = -1
                goto L68
            L6c:
                java.lang.String r4 = r8.getId()
                java.lang.String r3 = "ShelfItem"
                r6 = 96
                android.view.View r1 = r10.f30564d
                r5 = 0
                N8.c$b r9 = com.apple.android.music.metrics.c.c(r0, r1, r2, r3, r4, r5, r6)
                N8.d r10 = r7.getImpressionLogger()
                if (r10 == 0) goto L90
                N8.c r9 = r9.a()
                java.lang.String r8 = r8.getId()
                r10.k(r9, r8)
                return
            L8d:
                r11.a()
            L90:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class Q implements com.airbnb.epoxy.b0<com.apple.android.music.w1, com.airbnb.epoxy.AbstractC3235l.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.lang.Integer f44932a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public java.lang.Integer f44933b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f44934c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.Recommendation f44935d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.listennow.ListenNowEpoxyController f44936e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ androidx.lifecycle.MutableLiveData<java.lang.String[]> f44937f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.S0 f44938g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ androidx.lifecycle.K<java.lang.String[]> f44939h;

        public Q(com.apple.android.music.mediaapi.models.MediaEntity r1, com.apple.android.music.mediaapi.models.Recommendation r2, com.apple.android.music.listennow.ListenNowEpoxyController r3, androidx.lifecycle.MutableLiveData<java.lang.String[]> r4, com.apple.android.music.common.S0 r5, androidx.lifecycle.K<java.lang.String[]> r6) {
                r0 = this;
                r0.<init>()
                r0.f44934c = r1
                r0.f44935d = r2
                r0.f44936e = r3
                r0.f44937f = r4
                r0.f44938g = r5
                r0.f44939h = r6
                return
        }

        public final void a(p338q8.Oe r3) {
                r2 = this;
                java.lang.Integer r0 = r2.f44932a
                if (r0 == 0) goto L1e
                int r0 = r0.intValue()
                r1 = 1
                if (r0 <= r1) goto L18
                java.lang.String r0 = r3.f70778j0
                if (r0 == 0) goto L15
                boolean r0 = Gj.A.Q(r0)
                if (r0 == 0) goto L18
            L15:
                r0 = 8
                goto L19
            L18:
                r0 = 0
            L19:
                com.apple.android.music.common.views.CustomTextView r3 = r3.f70768Z
                r3.setVisibility(r0)
            L1e:
                r3 = 0
                r2.f44932a = r3
                r2.f44933b = r3
                return
        }

        @Override // com.airbnb.epoxy.b0
        public final void onModelBound(com.airbnb.epoxy.AbstractC3245w r11, com.airbnb.epoxy.AbstractC3235l.a r12, int r13) {
                r10 = this;
                com.apple.android.music.w1 r11 = (com.apple.android.music.w1) r11
                com.airbnb.epoxy.l$a r12 = (com.airbnb.epoxy.AbstractC3235l.a) r12
                r11 = 0
                if (r12 == 0) goto La
                androidx.databinding.ViewDataBinding r12 = r12.f37500a
                goto Lb
            La:
                r12 = r11
            Lb:
                boolean r0 = r12 instanceof p338q8.Oe
                if (r0 == 0) goto L12
                q8.Oe r12 = (p338q8.Oe) r12
                goto L13
            L12:
                r12 = r11
            L13:
                if (r12 == 0) goto Lc0
                C3.B r0 = new C3.B
                r1 = 2
                r0.<init>(r10, r1, r12)
                com.apple.android.music.common.views.CustomTextView r1 = r12.f70770b0
                r1.post(r0)
                com.apple.android.music.listennow.C r0 = new com.apple.android.music.listennow.C
                r0.<init>(r10, r12)
                com.apple.android.music.common.views.CustomTextView r1 = r12.f70768Z
                r1.post(r0)
                androidx.constraintlayout.widget.ConstraintLayout r0 = r12.f70769a0
                android.view.ViewGroup$LayoutParams r1 = r0.getLayoutParams()
                com.apple.android.music.listennow.ListenNowEpoxyController r2 = r10.f44936e
                android.content.Context r3 = com.apple.android.music.listennow.ListenNowEpoxyController.access$getMCtx$p(r2)
                android.content.res.Resources r3 = r3.getResources()
                r4 = 2131427342(0x7f0b000e, float:1.8476298E38)
                int r3 = r3.getInteger(r4)
                r1.height = r3
                r0.setLayoutParams(r1)
                com.apple.android.music.listennow.D r1 = new com.apple.android.music.listennow.D
                com.apple.android.music.mediaapi.models.MediaEntity r3 = r10.f44934c
                com.apple.android.music.common.S0 r4 = r10.f44938g
                r5 = 0
                r1.<init>(r4, r3, r13, r5)
                r0.setOnClickListener(r1)
                com.apple.android.music.listennow.E r1 = new com.apple.android.music.listennow.E
                r1.<init>(r4, r3, r13)
                r0.setOnLongClickListener(r1)
                com.apple.android.music.mediaapi.models.Recommendation r0 = r10.f44935d
                java.lang.String r7 = r0.getId()
                java.lang.String r6 = "ShelfItem"
                r9 = 96
                android.view.View r4 = r12.f30564d
                r8 = 0
                r5 = r13
                N8.c$b r13 = com.apple.android.music.metrics.c.c(r3, r4, r5, r6, r7, r8, r9)
                N8.d r1 = r2.getImpressionLogger()
                if (r1 == 0) goto L7e
                N8.c r13 = r13.a()
                java.lang.String r0 = r0.getId()
                r1.k(r13, r0)
            L7e:
                java.lang.Integer r13 = java.lang.Integer.valueOf(r5)
                android.view.View r0 = r12.f30564d
                r1 = 2131363718(0x7f0a0786, float:1.8347253E38)
                r0.setTag(r1, r13)
                java.lang.Long r13 = r3.getPersistentId()
                if (r13 == 0) goto Lc0
                androidx.lifecycle.MutableLiveData<java.lang.String[]> r6 = r10.f44937f
                java.lang.Object r13 = r6.getValue()
                if (r13 != 0) goto Lc0
                androidx.lifecycle.C r13 = com.apple.android.music.listennow.ListenNowEpoxyController.access$getMViewLifecycleOwner$p(r2)
                r12.g0(r13)
                androidx.lifecycle.C r12 = com.apple.android.music.listennow.ListenNowEpoxyController.access$getMViewLifecycleOwner$p(r2)
                if (r12 == 0) goto Lac
                androidx.lifecycle.K<java.lang.String[]> r10 = r10.f44939h
                if (r10 == 0) goto Lac
                r6.observe(r12, r10)
            Lac:
                r10 = 0
                com.apple.android.music.model.CollectionItemView r5 = r3.toCollectionItemView(r11, r10)
                if (r5 == 0) goto Lc0
                com.apple.android.music.model.extensions.DelegatingCollectionItemView r4 = new com.apple.android.music.model.extensions.DelegatingCollectionItemView
                r7 = 0
                r8 = 4
                r9 = 0
                r4.<init>(r5, r6, r7, r8, r9)
                com.apple.android.music.common.N r10 = com.apple.android.music.common.N.INSTANCE
                r10.w(r4)
            Lc0:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class R implements com.airbnb.epoxy.g0<com.apple.android.music.w1, com.airbnb.epoxy.AbstractC3235l.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.lifecycle.K<java.lang.String[]> f44940a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ androidx.lifecycle.MutableLiveData<java.lang.String[]> f44941b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.listennow.ListenNowEpoxyController f44942c;

        public R(androidx.lifecycle.K<java.lang.String[]> r1, androidx.lifecycle.MutableLiveData<java.lang.String[]> r2, com.apple.android.music.listennow.ListenNowEpoxyController r3) {
                r0 = this;
                r0.<init>()
                r0.f44940a = r1
                r0.f44941b = r2
                r0.f44942c = r3
                return
        }

        @Override // com.airbnb.epoxy.g0
        public final void d(com.airbnb.epoxy.AbstractC3245w r2, com.airbnb.epoxy.AbstractC3235l.a r3) {
                r1 = this;
                com.apple.android.music.w1 r2 = (com.apple.android.music.w1) r2
                com.airbnb.epoxy.l$a r3 = (com.airbnb.epoxy.AbstractC3235l.a) r3
                androidx.lifecycle.K<java.lang.String[]> r2 = r1.f44940a
                if (r2 == 0) goto Ld
                androidx.lifecycle.MutableLiveData<java.lang.String[]> r0 = r1.f44941b
                r0.removeObserver(r2)
            Ld:
                r2 = 0
                if (r3 == 0) goto L13
                androidx.databinding.ViewDataBinding r3 = r3.f37500a
                goto L14
            L13:
                r3 = r2
            L14:
                boolean r0 = r3 instanceof p338q8.Oe
                if (r0 == 0) goto L1b
                r2 = r3
                q8.Oe r2 = (p338q8.Oe) r2
            L1b:
                if (r2 == 0) goto L3c
                androidx.constraintlayout.widget.ConstraintLayout r3 = r2.f70769a0
                android.view.ViewGroup$LayoutParams r3 = r3.getLayoutParams()
                com.apple.android.music.listennow.ListenNowEpoxyController r1 = r1.f44942c
                android.content.Context r1 = com.apple.android.music.listennow.ListenNowEpoxyController.access$getMCtx$p(r1)
                android.content.res.Resources r1 = r1.getResources()
                r0 = 2131427343(0x7f0b000f, float:1.84763E38)
                int r1 = r1.getInteger(r0)
                r3.height = r1
                com.apple.android.music.common.views.CustomTextView r1 = r2.f70768Z
                r2 = 0
                r1.setVisibility(r2)
            L3c:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class S implements com.airbnb.epoxy.i0<com.apple.android.music.w1, com.airbnb.epoxy.AbstractC3235l.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f44943a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.listennow.ListenNowEpoxyController f44944b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.Recommendation f44945c;

        public S(com.apple.android.music.mediaapi.models.MediaEntity r1, com.apple.android.music.listennow.ListenNowEpoxyController r2, com.apple.android.music.mediaapi.models.Recommendation r3) {
                r0 = this;
                r0.<init>()
                r0.f44943a = r1
                r0.f44944b = r2
                r0.f44945c = r3
                return
        }

        @Override // com.airbnb.epoxy.i0
        public final void g(com.airbnb.epoxy.AbstractC3245w r9, com.airbnb.epoxy.AbstractC3235l.a r10, int r11) {
                r8 = this;
                com.apple.android.music.w1 r9 = (com.apple.android.music.w1) r9
                com.airbnb.epoxy.l$a r10 = (com.airbnb.epoxy.AbstractC3235l.a) r10
                r9 = 0
                if (r10 == 0) goto La
                androidx.databinding.ViewDataBinding r10 = r10.f37500a
                goto Lb
            La:
                r10 = r9
            Lb:
                boolean r0 = r10 instanceof p338q8.Oe
                if (r0 == 0) goto L12
                q8.Oe r10 = (p338q8.Oe) r10
                goto L13
            L12:
                r10 = r9
            L13:
                if (r10 == 0) goto L90
                com.apple.android.music.listennow.ListenNowEpoxyController.access$getTAG$cp()
                com.apple.android.music.mediaapi.models.MediaEntity r0 = r8.f44943a
                r0.getTitle()
                r0.getId()
                com.apple.android.music.listennow.ListenNowEpoxyController r7 = r8.f44944b
                com.apple.android.music.mediaapi.models.Recommendation r8 = r8.f44945c
                r1 = 5
                if (r11 == r1) goto L39
                r9 = 6
                if (r11 == r9) goto L2b
                goto L90
            L2b:
                N8.d r9 = r7.getImpressionLogger()
                if (r9 == 0) goto L90
                java.lang.String r8 = r8.getId()
                r9.i(r0, r8)
                return
            L39:
                Xa.b r11 = com.apple.android.music.listennow.ListenNowEpoxyController.access$getMSocialBadging$p(r7)
                r11.a(r0)
                N8.d r11 = r7.getImpressionLogger()
                if (r11 == 0) goto L4f
                java.lang.String r1 = r8.getId()
                N8.c r11 = r11.d(r0, r1)
                goto L50
            L4f:
                r11 = r9
            L50:
                if (r11 != 0) goto L8d
                r11 = 2131363718(0x7f0a0786, float:1.8347253E38)
                android.view.View r1 = r10.f30564d
                java.lang.Object r11 = r1.getTag(r11)
                boolean r1 = r11 instanceof java.lang.Integer
                if (r1 == 0) goto L62
                r9 = r11
                java.lang.Integer r9 = (java.lang.Integer) r9
            L62:
                if (r9 == 0) goto L6a
                int r9 = r9.intValue()
            L68:
                r2 = r9
                goto L6c
            L6a:
                r9 = -1
                goto L68
            L6c:
                java.lang.String r4 = r8.getId()
                java.lang.String r3 = "ShelfItem"
                r6 = 96
                android.view.View r1 = r10.f30564d
                r5 = 0
                N8.c$b r9 = com.apple.android.music.metrics.c.c(r0, r1, r2, r3, r4, r5, r6)
                N8.d r10 = r7.getImpressionLogger()
                if (r10 == 0) goto L90
                N8.c r9 = r9.a()
                java.lang.String r8 = r8.getId()
                r10.k(r9, r8)
                return
            L8d:
                r11.a()
            L90:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class T implements com.airbnb.epoxy.b0<p054c8.a, com.apple.android.music.common.recyclerview.AbsolutePeekCarousel> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.listennow.ListenNowEpoxyController f44946a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.Recommendation f44947b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f44948c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ N8.c.b f44949d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ p054c8.b f44950e;

        public T(com.apple.android.music.listennow.ListenNowEpoxyController r1, com.apple.android.music.mediaapi.models.Recommendation r2, int r3, N8.c.b r4, p054c8.b r5) {
                r0 = this;
                r0.<init>()
                r0.f44946a = r1
                r0.f44947b = r2
                r0.f44948c = r3
                r0.f44949d = r4
                r0.f44950e = r5
                return
        }

        @Override // com.airbnb.epoxy.b0
        public final void onModelBound(com.airbnb.epoxy.AbstractC3245w r1, com.apple.android.music.common.recyclerview.AbsolutePeekCarousel r2, int r3) {
                r0 = this;
                c8.a r1 = (p054c8.a) r1
                com.apple.android.music.common.recyclerview.AbsolutePeekCarousel r2 = (com.apple.android.music.common.recyclerview.AbsolutePeekCarousel) r2
                if (r2 == 0) goto Le
                c8.b r1 = r0.f44950e
                r1.c(r2)
                r1.a(r2)
            Le:
                com.apple.android.music.listennow.ListenNowEpoxyController r1 = r0.f44946a
                com.apple.android.music.mediaapi.models.Recommendation r2 = r0.f44947b
                int r3 = r0.f44948c
                N8.c$b r0 = r0.f44949d
                com.apple.android.music.listennow.ListenNowEpoxyController.access$logRecommendationImpression(r1, r2, r3, r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class U implements com.airbnb.epoxy.g0<p054c8.a, com.apple.android.music.common.recyclerview.AbsolutePeekCarousel> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p054c8.b f44951a;

        public U(p054c8.b r1) {
                r0 = this;
                r0.<init>()
                r0.f44951a = r1
                return
        }

        @Override // com.airbnb.epoxy.g0
        public final void d(com.airbnb.epoxy.AbstractC3245w r1, com.apple.android.music.common.recyclerview.AbsolutePeekCarousel r2) {
                r0 = this;
                c8.a r1 = (p054c8.a) r1
                com.apple.android.music.common.recyclerview.AbsolutePeekCarousel r2 = (com.apple.android.music.common.recyclerview.AbsolutePeekCarousel) r2
                if (r2 == 0) goto Lb
                c8.b r0 = r0.f44951a
                r0.c(r2)
            Lb:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class V implements com.airbnb.epoxy.i0<p054c8.a, com.apple.android.music.common.recyclerview.AbsolutePeekCarousel> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.listennow.ListenNowEpoxyController f44952a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.Recommendation f44953b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f44954c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ N8.c.b f44955d;

        public V(com.apple.android.music.listennow.ListenNowEpoxyController r1, com.apple.android.music.mediaapi.models.Recommendation r2, int r3, N8.c.b r4) {
                r0 = this;
                r0.<init>()
                r0.f44952a = r1
                r0.f44953b = r2
                r0.f44954c = r3
                r0.f44955d = r4
                return
        }

        @Override // com.airbnb.epoxy.i0
        public final void g(com.airbnb.epoxy.AbstractC3245w r1, com.apple.android.music.common.recyclerview.AbsolutePeekCarousel r2, int r3) {
                r0 = this;
                c8.a r1 = (p054c8.a) r1
                com.apple.android.music.common.recyclerview.AbsolutePeekCarousel r2 = (com.apple.android.music.common.recyclerview.AbsolutePeekCarousel) r2
                if (r3 != 0) goto L11
                com.apple.android.music.listennow.ListenNowEpoxyController r1 = r0.f44952a
                com.apple.android.music.mediaapi.models.Recommendation r2 = r0.f44953b
                int r3 = r0.f44954c
                N8.c$b r0 = r0.f44955d
                com.apple.android.music.listennow.ListenNowEpoxyController.access$logRecommendationImpression(r1, r2, r3, r0)
            L11:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class W extends p054c8.a {

        /* JADX INFO: renamed from: X, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.listennow.ListenNowEpoxyController f44956X;

        public W(com.apple.android.music.listennow.ListenNowEpoxyController r1) {
                r0 = this;
                r0.f44956X = r1
                r0.<init>()
                return
        }

        @Override // com.airbnb.epoxy.AbstractC3245w
        public final void u(com.apple.android.music.common.recyclerview.AbsolutePeekCarousel r2) {
                r1 = this;
                com.apple.android.music.common.recyclerview.AbsolutePeekCarousel r2 = (com.apple.android.music.common.recyclerview.AbsolutePeekCarousel) r2
                java.lang.String r0 = "view"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.android.music.listennow.ListenNowEpoxyController r1 = r1.f44956X
                N8.d r0 = r1.getImpressionLogger()
                if (r0 == 0) goto L13
                r0.a(r2)
                return
            L13:
                java.util.Set r1 = com.apple.android.music.listennow.ListenNowEpoxyController.access$getMImpressionRecyclerViews(r1)
                r1.add(r2)
                return
        }

        @Override // com.airbnb.epoxy.AbstractC3245w
        public final void v(com.apple.android.music.common.recyclerview.AbsolutePeekCarousel r2) {
                r1 = this;
                com.apple.android.music.common.recyclerview.AbsolutePeekCarousel r2 = (com.apple.android.music.common.recyclerview.AbsolutePeekCarousel) r2
                java.lang.String r0 = "view"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.android.music.listennow.ListenNowEpoxyController r1 = r1.f44956X
                N8.d r0 = r1.getImpressionLogger()
                if (r0 == 0) goto L13
                r0.m(r2)
                return
            L13:
                java.util.Set r1 = com.apple.android.music.listennow.ListenNowEpoxyController.access$getMImpressionRecyclerViews(r1)
                r1.remove(r2)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class X implements com.airbnb.epoxy.b0<com.apple.android.music.r1, com.airbnb.epoxy.AbstractC3235l.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f44957a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f44958b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.Recommendation f44959c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.internals.EditorialCard f44960d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.internals.EditorialVideo f44961e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.listennow.ListenNowEpoxyController f44962f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.internals.EditorialVideo.Flavor f44963g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ boolean f44964h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.S0 f44965j;

        public X(com.apple.android.music.mediaapi.models.MediaEntity r1, int r2, com.apple.android.music.mediaapi.models.Recommendation r3, com.apple.android.music.mediaapi.models.internals.EditorialCard r4, com.apple.android.music.mediaapi.models.internals.EditorialVideo r5, com.apple.android.music.listennow.ListenNowEpoxyController r6, com.apple.android.music.mediaapi.models.internals.EditorialVideo.Flavor r7, boolean r8, com.apple.android.music.common.S0 r9) {
                r0 = this;
                r0.<init>()
                r0.f44957a = r1
                r0.f44958b = r2
                r0.f44959c = r3
                r0.f44960d = r4
                r0.f44961e = r5
                r0.f44962f = r6
                r0.f44963g = r7
                r0.f44964h = r8
                r0.f44965j = r9
                return
        }

        @Override // com.airbnb.epoxy.b0
        public final void onModelBound(com.airbnb.epoxy.AbstractC3245w r17, com.airbnb.epoxy.AbstractC3235l.a r18, int r19) {
                r16 = this;
                r0 = r16
                r2 = r17
                com.apple.android.music.r1 r2 = (com.apple.android.music.r1) r2
                r1 = r18
                com.airbnb.epoxy.l$a r1 = (com.airbnb.epoxy.AbstractC3235l.a) r1
                r7 = 0
                if (r1 == 0) goto L10
                androidx.databinding.ViewDataBinding r1 = r1.f37500a
                goto L11
            L10:
                r1 = r7
            L11:
                boolean r3 = r1 instanceof p338q8.AbstractC6100re
                if (r3 == 0) goto L19
                q8.re r1 = (p338q8.AbstractC6100re) r1
                r8 = r1
                goto L1a
            L19:
                r8 = r7
            L1a:
                if (r8 == 0) goto L99
                android.os.Bundle r6 = new android.os.Bundle
                r6.<init>()
                com.apple.android.music.mediaapi.models.internals.EditorialVideo$Flavor r1 = r0.f44963g
                com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor r1 = r1.getFallbackArt()
                java.lang.String r3 = "KEY_ARTWORK_FLAVOR"
                r6.putSerializable(r3, r1)
                java.lang.String r1 = "KEY_IS_LIVE_NOW"
                boolean r3 = r0.f44964h
                r6.putBoolean(r1, r3)
                com.apple.android.music.listennow.F r1 = new com.apple.android.music.listennow.F
                com.apple.android.music.listennow.ListenNowEpoxyController r3 = r0.f44962f
                com.apple.android.music.mediaapi.models.MediaEntity r4 = r0.f44957a
                com.apple.android.music.common.S0 r5 = r0.f44965j
                r1.<init>(r2, r3, r4, r5, r6)
                androidx.constraintlayout.widget.ConstraintLayout r2 = r8.f73391X
                r2.setOnClickListener(r1)
                com.apple.android.music.listennow.G r1 = new com.apple.android.music.listennow.G
                r1.<init>(r5, r4, r6)
                r2.setOnLongClickListener(r1)
                com.apple.android.music.mediaapi.models.Recommendation r1 = r0.f44959c
                java.lang.String r13 = r1.getId()
                java.lang.String r12 = "PosterItem"
                r15 = 96
                android.view.View r10 = r8.f30564d
                int r11 = r0.f44958b
                r14 = 0
                r9 = r4
                N8.c$b r2 = com.apple.android.music.metrics.c.c(r9, r10, r11, r12, r13, r14, r15)
                com.apple.android.music.mediaapi.models.internals.EditorialCard r5 = r0.f44960d
                java.lang.String r6 = r5.getExplanation()
                if (r6 != 0) goto L6b
                java.lang.String r6 = r4.getExplanation()
            L6b:
                r2.f13242j = r6
                java.lang.String r4 = r5.getCaption()
                r2.f13243k = r4
                com.apple.android.music.mediaapi.models.internals.EditorialVideo r0 = r0.f44961e
                if (r0 == 0) goto L7b
                java.lang.String r7 = r0.getHlsVideoUrl()
            L7b:
                if (r7 == 0) goto L7f
                r0 = 1
                goto L80
            L7f:
                r0 = 0
            L80:
                r2.l = r0
                java.lang.String r0 = r1.getRecommendationId()
                r2.f13245n = r0
                N8.d r0 = r3.getImpressionLogger()
                if (r0 == 0) goto L99
                N8.c r2 = r2.a()
                java.lang.String r1 = r1.getId()
                r0.k(r2, r1)
            L99:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class Y implements com.airbnb.epoxy.i0<com.apple.android.music.r1, com.airbnb.epoxy.AbstractC3235l.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.listennow.ListenNowEpoxyController f44966a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f44967b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.Recommendation f44968c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f44969d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.internals.EditorialCard f44970e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.internals.EditorialVideo f44971f;

        public Y(com.apple.android.music.listennow.ListenNowEpoxyController r1, com.apple.android.music.mediaapi.models.MediaEntity r2, com.apple.android.music.mediaapi.models.Recommendation r3, int r4, com.apple.android.music.mediaapi.models.internals.EditorialCard r5, com.apple.android.music.mediaapi.models.internals.EditorialVideo r6) {
                r0 = this;
                r0.<init>()
                r0.f44966a = r1
                r0.f44967b = r2
                r0.f44968c = r3
                r0.f44969d = r4
                r0.f44970e = r5
                r0.f44971f = r6
                return
        }

        @Override // com.airbnb.epoxy.i0
        public final void g(com.airbnb.epoxy.AbstractC3245w r13, com.airbnb.epoxy.AbstractC3235l.a r14, int r15) {
                r12 = this;
                com.apple.android.music.r1 r13 = (com.apple.android.music.r1) r13
                com.airbnb.epoxy.l$a r14 = (com.airbnb.epoxy.AbstractC3235l.a) r14
                com.apple.android.music.mediaapi.models.MediaEntity r0 = r12.f44967b
                com.apple.android.music.listennow.ListenNowEpoxyController r13 = r12.f44966a
                if (r15 != 0) goto L11
                Xa.b r1 = com.apple.android.music.listennow.ListenNowEpoxyController.access$getMSocialBadging$p(r13)
                r1.a(r0)
            L11:
                r7 = 0
                if (r14 == 0) goto L17
                androidx.databinding.ViewDataBinding r14 = r14.f37500a
                goto L18
            L17:
                r14 = r7
            L18:
                boolean r1 = r14 instanceof p338q8.AbstractC6100re
                if (r1 == 0) goto L1f
                q8.re r14 = (p338q8.AbstractC6100re) r14
                goto L20
            L1f:
                r14 = r7
            L20:
                if (r14 == 0) goto L197
                com.apple.android.music.listennow.ListenNowEpoxyController.access$getTAG$cp()
                r0.getTitle()
                r0.getId()
                android.view.TextureView r1 = r14.f73398e0
                android.view.TextureView$SurfaceTextureListener r1 = r1.getSurfaceTextureListener()
                com.apple.android.music.mediaapi.models.Recommendation r8 = r12.f44968c
                com.apple.android.music.mediaapi.models.internals.EditorialCard r9 = r12.f44970e
                r10 = 0
                r11 = 1
                int r2 = r12.f44969d
                com.apple.android.music.mediaapi.models.internals.EditorialVideo r12 = r12.f44971f
                if (r15 == 0) goto L133
                if (r15 == r11) goto Led
                r12 = 2
                if (r15 == r12) goto L9a
                r12 = 3
                if (r15 == r12) goto L47
                goto L197
            L47:
                java.lang.String r12 = r14.f73401h0
                if (r12 == 0) goto L197
                boolean r12 = r1 instanceof Y7.d
                if (r12 == 0) goto L197
                com.apple.android.music.listennow.ListenNowEpoxyController.access$getTAG$cp()
                Y7.d r1 = (Y7.d) r1
                boolean r12 = r1.c()
                if (r12 == 0) goto L197
                r1.a()
                java.lang.String r4 = r8.getId()
                java.lang.String r3 = "PosterItem"
                r6 = 96
                android.view.View r1 = r14.f30564d
                r5 = 0
                N8.c$b r12 = com.apple.android.music.metrics.c.c(r0, r1, r2, r3, r4, r5, r6)
                java.lang.String r14 = r9.getExplanation()
                if (r14 != 0) goto L76
                java.lang.String r14 = r0.getExplanation()
            L76:
                r12.f13242j = r14
                java.lang.String r14 = r9.getCaption()
                r12.f13243k = r14
                r12.l = r11
                r12.f13244m = r10
                java.lang.String r14 = r8.getRecommendationId()
                r12.f13245n = r14
                N8.d r13 = r13.getImpressionLogger()
                if (r13 == 0) goto L197
                N8.c r12 = r12.a()
                java.lang.String r14 = r8.getId()
                r13.k(r12, r14)
                return
            L9a:
                java.lang.String r12 = r14.f73401h0
                if (r12 == 0) goto L197
                boolean r12 = r1 instanceof Y7.d
                if (r12 == 0) goto L197
                com.apple.android.music.listennow.ListenNowEpoxyController.access$getTAG$cp()
                Y7.d r1 = (Y7.d) r1
                boolean r12 = r1.c()
                if (r12 != 0) goto L197
                r1.b()
                java.lang.String r4 = r8.getId()
                java.lang.String r3 = "PosterItem"
                r6 = 96
                android.view.View r1 = r14.f30564d
                r5 = 0
                N8.c$b r12 = com.apple.android.music.metrics.c.c(r0, r1, r2, r3, r4, r5, r6)
                java.lang.String r14 = r9.getExplanation()
                if (r14 != 0) goto Lc9
                java.lang.String r14 = r0.getExplanation()
            Lc9:
                r12.f13242j = r14
                java.lang.String r14 = r9.getCaption()
                r12.f13243k = r14
                r12.l = r11
                r12.f13244m = r11
                java.lang.String r14 = r8.getRecommendationId()
                r12.f13245n = r14
                N8.d r13 = r13.getImpressionLogger()
                if (r13 == 0) goto L197
                N8.c r12 = r12.a()
                java.lang.String r14 = r8.getId()
                r13.k(r12, r14)
                return
            Led:
                com.apple.android.music.listennow.ListenNowEpoxyController.access$getTAG$cp()
                java.lang.String r14 = r14.f73401h0
                if (r14 == 0) goto L103
                boolean r14 = r1 instanceof Y7.d
                if (r14 == 0) goto L103
                Y7.d r1 = (Y7.d) r1
                boolean r14 = r1.c()
                if (r14 == 0) goto L103
                r1.a()
            L103:
                N8.d r14 = r13.getImpressionLogger()
                if (r14 == 0) goto L112
                java.lang.String r15 = r8.getId()
                N8.c r14 = r14.d(r0, r15)
                goto L113
            L112:
                r14 = r7
            L113:
                if (r14 == 0) goto L121
                if (r12 == 0) goto L11b
                java.lang.String r7 = r12.getHlsVideoUrl()
            L11b:
                if (r7 == 0) goto L11e
                goto L11f
            L11e:
                r11 = r10
            L11f:
                r14.f13228r = r11
            L121:
                if (r14 == 0) goto L125
                r14.f13229s = r10
            L125:
                N8.d r12 = r13.getImpressionLogger()
                if (r12 == 0) goto L197
                java.lang.String r13 = r8.getId()
                r12.i(r0, r13)
                return
            L133:
                N8.d r15 = r13.getImpressionLogger()
                if (r15 == 0) goto L142
                java.lang.String r1 = r8.getId()
                N8.c r15 = r15.d(r0, r1)
                goto L143
            L142:
                r15 = r7
            L143:
                if (r15 != 0) goto L189
                java.lang.String r4 = r8.getId()
                java.lang.String r3 = "PosterItem"
                r6 = 96
                android.view.View r1 = r14.f30564d
                r5 = 0
                N8.c$b r14 = com.apple.android.music.metrics.c.c(r0, r1, r2, r3, r4, r5, r6)
                java.lang.String r15 = r9.getExplanation()
                if (r15 != 0) goto L15e
                java.lang.String r15 = r0.getExplanation()
            L15e:
                r14.f13242j = r15
                java.lang.String r15 = r9.getCaption()
                r14.f13243k = r15
                if (r12 == 0) goto L16c
                java.lang.String r7 = r12.getHlsVideoUrl()
            L16c:
                if (r7 == 0) goto L16f
                r10 = r11
            L16f:
                r14.l = r10
                java.lang.String r12 = r8.getRecommendationId()
                r14.f13245n = r12
                N8.d r12 = r13.getImpressionLogger()
                if (r12 == 0) goto L197
                N8.c r13 = r14.a()
                java.lang.String r14 = r8.getId()
                r12.k(r13, r14)
                return
            L189:
                if (r12 == 0) goto L18f
                java.lang.String r7 = r12.getHlsVideoUrl()
            L18f:
                if (r7 == 0) goto L192
                r10 = r11
            L192:
                r15.f13228r = r10
                r15.a()
            L197:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class Z extends com.apple.android.music.r1 {

        /* JADX INFO: renamed from: W, reason: collision with root package name */
        public final /* synthetic */ kotlin.jvm.internal.F f44972W;

        /* JADX INFO: renamed from: X, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.listennow.ListenNowEpoxyController f44973X;

        /* JADX INFO: renamed from: Y, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.internals.EditorialCard f44974Y;

        /* JADX INFO: renamed from: Z, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f44975Z;

        /* JADX INFO: renamed from: a0, reason: collision with root package name */
        public final /* synthetic */ kotlin.jvm.internal.F f44976a0;

        /* JADX INFO: renamed from: b0, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.internals.EditorialCard f44977b0;

        /* JADX INFO: renamed from: c0, reason: collision with root package name */
        public final /* synthetic */ kotlin.jvm.internal.F f44978c0;

        /* JADX INFO: renamed from: d0, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f44979d0;

        public Z(kotlin.jvm.internal.F r1, com.apple.android.music.listennow.ListenNowEpoxyController r2, com.apple.android.music.mediaapi.models.internals.EditorialCard r3, com.apple.android.music.mediaapi.models.MediaEntity r4, kotlin.jvm.internal.F r5, com.apple.android.music.mediaapi.models.internals.EditorialCard r6, kotlin.jvm.internal.F r7, com.apple.android.music.mediaapi.models.MediaEntity r8) {
                r0 = this;
                r0.f44972W = r1
                r0.f44973X = r2
                r0.f44974Y = r3
                r0.f44975Z = r4
                r0.f44976a0 = r5
                r0.f44977b0 = r6
                r0.f44978c0 = r7
                r0.f44979d0 = r8
                r0.<init>()
                return
        }

        @Override // com.airbnb.epoxy.D
        public final /* bridge */ /* synthetic */ void E(com.airbnb.epoxy.AbstractC3243u r1) {
                r0 = this;
                com.airbnb.epoxy.l$a r1 = (com.airbnb.epoxy.AbstractC3235l.a) r1
                r0.N(r1)
                return
        }

        @Override // com.airbnb.epoxy.D
        public final /* bridge */ /* synthetic */ void F(com.airbnb.epoxy.AbstractC3243u r1) {
                r0 = this;
                com.airbnb.epoxy.l$a r1 = (com.airbnb.epoxy.AbstractC3235l.a) r1
                r0.O(r1)
                return
        }

        @Override // com.airbnb.epoxy.AbstractC3235l
        public final void J(com.airbnb.epoxy.AbstractC3235l.a r8, com.airbnb.epoxy.AbstractC3245w<?> r9) {
                r7 = this;
                java.lang.String r0 = "holder"
                kotlin.jvm.internal.l.g(r8, r0)
                super.J(r8, r9)
                androidx.databinding.ViewDataBinding r8 = r8.f37500a
                kotlin.jvm.internal.l.d(r8)
                com.apple.android.music.listennow.ListenNowEpoxyController r0 = r7.f44973X
                java.lang.String r1 = "upcomingTime(...)"
                java.lang.String r2 = "liveBadge"
                java.lang.String r3 = "upcomingText"
                boolean r4 = r9 instanceof com.apple.android.music.r1
                if (r4 == 0) goto Ldf
                boolean r4 = r8 instanceof p338q8.AbstractC6100re
                if (r4 == 0) goto Ldf
                r4 = r9
                com.apple.android.music.r1 r4 = (com.apple.android.music.r1) r4
                java.lang.String r5 = r4.f47990U
                if (r5 == 0) goto L4d
                int r5 = r5.length()
                if (r5 <= 0) goto L4d
                java.lang.Boolean r5 = r7.f47989T
                boolean r5 = r5.booleanValue()
                if (r5 == 0) goto L4d
                r1 = r8
                q8.re r1 = (p338q8.AbstractC6100re) r1
                q8.D3 r5 = r1.f73397d0
                com.apple.android.music.common.views.CustomTextView r6 = r5.f69756X
                java.lang.String r4 = r4.f47990U
                r6.setText(r4)
                android.view.View r1 = r1.f73394a0
                kotlin.jvm.internal.l.f(r1, r2)
                com.apple.android.music.common.views.CustomTextView r2 = r5.f69756X
                kotlin.jvm.internal.l.f(r2, r3)
                com.apple.android.music.listennow.ListenNowEpoxyController.access$animateLiveBadgingTransition(r0, r1, r2)
                goto L10b
            L4d:
                java.lang.Boolean r5 = r4.f47989T
                boolean r5 = r5.booleanValue()
                if (r5 == 0) goto L73
                java.lang.String r5 = r7.f47990U
                if (r5 == 0) goto L73
                int r5 = r5.length()
                if (r5 <= 0) goto L73
                r1 = r8
                q8.re r1 = (p338q8.AbstractC6100re) r1
                q8.D3 r4 = r1.f73397d0
                com.apple.android.music.common.views.CustomTextView r4 = r4.f69756X
                kotlin.jvm.internal.l.f(r4, r3)
                android.view.View r1 = r1.f73394a0
                kotlin.jvm.internal.l.f(r1, r2)
                com.apple.android.music.listennow.ListenNowEpoxyController.access$animateLiveBadgingTransition(r0, r4, r1)
                goto L10b
            L73:
                java.lang.Boolean r5 = r4.f47989T
                boolean r5 = r5.booleanValue()
                if (r5 == 0) goto L90
                java.lang.Boolean r5 = r7.f47989T
                boolean r5 = r5.booleanValue()
                if (r5 != 0) goto L90
                r1 = r8
                q8.re r1 = (p338q8.AbstractC6100re) r1
                android.view.View r1 = r1.f73394a0
                kotlin.jvm.internal.l.f(r1, r2)
                com.apple.android.music.listennow.ListenNowEpoxyController.access$animateLiveBadgingExpiration(r0, r1)
                goto L10b
            L90:
                java.lang.String r2 = r4.f47990U
                if (r2 == 0) goto Lb9
                int r2 = r2.length()
                if (r2 <= 0) goto Lb9
                java.lang.String r2 = r7.f47990U
                if (r2 == 0) goto La4
                int r2 = r2.length()
                if (r2 != 0) goto Lb9
            La4:
                r1 = r8
                q8.re r1 = (p338q8.AbstractC6100re) r1
                q8.D3 r1 = r1.f73397d0
                com.apple.android.music.common.views.CustomTextView r2 = r1.f69756X
                java.lang.String r4 = r4.f47990U
                r2.setText(r4)
                com.apple.android.music.common.views.CustomTextView r1 = r1.f69756X
                kotlin.jvm.internal.l.f(r1, r3)
                com.apple.android.music.listennow.ListenNowEpoxyController.access$animateLiveBadgingExpiration(r0, r1)
                goto L10b
            Lb9:
                java.lang.String r2 = r4.f47990U
                if (r2 == 0) goto L10b
                java.lang.String r5 = r7.f47990U
                if (r5 == 0) goto L10b
                boolean r2 = r2.equals(r5)
                if (r2 != 0) goto L10b
                r2 = r8
                q8.re r2 = (p338q8.AbstractC6100re) r2
                q8.D3 r2 = r2.f73397d0
                com.apple.android.music.common.views.CustomTextView r2 = r2.f69756X
                kotlin.jvm.internal.l.f(r2, r3)
                java.lang.String r3 = r4.f47990U
                kotlin.jvm.internal.l.f(r3, r1)
                java.lang.String r4 = r7.f47990U
                kotlin.jvm.internal.l.f(r4, r1)
                com.apple.android.music.listennow.ListenNowEpoxyController.access$animateLiveBadgingUpdate(r0, r2, r3, r4)
                goto L10b
            Ldf:
                com.apple.android.music.listennow.ListenNowEpoxyController.access$getTAG$cp()
                kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
                java.lang.Class<com.apple.android.music.listennow.ListenNowEpoxyController$Z> r2 = com.apple.android.music.listennow.ListenNowEpoxyController.Z.class
                vi.d r2 = r1.b(r2)
                r2.i()
                java.lang.Class r2 = r9.getClass()
                vi.d r2 = r1.b(r2)
                r2.i()
                java.lang.Class r2 = r8.getClass()
                vi.d r1 = r1.b(r2)
                r1.i()
                java.lang.Throwable r1 = new java.lang.Throwable
                r1.<init>()
                r1.fillInStackTrace()
            L10b:
                boolean r1 = r9 instanceof com.apple.android.music.r1
                if (r1 == 0) goto L14b
                boolean r1 = r8 instanceof p338q8.AbstractC6100re
                if (r1 == 0) goto L14b
                java.lang.String r1 = r7.f47985H
                com.apple.android.music.r1 r9 = (com.apple.android.music.r1) r9
                java.lang.String r9 = r9.f47985H
                q8.re r8 = (p338q8.AbstractC6100re) r8
                java.lang.String r2 = "videoTexture"
                android.view.TextureView r8 = r8.f73398e0
                kotlin.jvm.internal.l.f(r8, r2)
                com.apple.android.music.mediaapi.models.internals.EditorialCard r2 = r7.f44977b0
                java.lang.String r3 = r2.getCaption()
                boolean r9 = com.apple.android.music.listennow.ListenNowEpoxyController.access$cardNeedsVideoPreparation(r0, r1, r9, r8, r3)
                if (r9 == 0) goto L14b
                com.apple.android.music.listennow.ListenNowEpoxyController.access$getTAG$cp()
                r2.getCaption()
                java.lang.String r1 = r7.f47985H
                java.lang.String r3 = r2.getCaption()
                com.apple.android.music.mediaapi.models.MediaEntity r9 = r7.f44979d0
                java.lang.String r4 = r9.getId()
                java.lang.String r5 = "PosterItem"
                r2 = r8
                com.apple.android.music.figarometrics.events.ComponentRenderEvent r8 = com.apple.android.music.listennow.ListenNowEpoxyController.access$prepareVideoForCard(r0, r1, r2, r3, r4, r5)
                kotlin.jvm.internal.F r7 = r7.f44978c0
                r7.f62969a = r8
            L14b:
                return
        }

        public final void N(com.airbnb.epoxy.AbstractC3235l.a r7) {
                r6 = this;
                java.lang.String r0 = "vh"
                kotlin.jvm.internal.l.g(r7, r0)
                androidx.databinding.ViewDataBinding r7 = r7.f37500a
                boolean r0 = r7 instanceof p338q8.AbstractC6100re
                if (r0 == 0) goto Le
                q8.re r7 = (p338q8.AbstractC6100re) r7
                goto Lf
            Le:
                r7 = 0
            Lf:
                if (r7 == 0) goto L32
                java.lang.String r1 = r7.f73401h0
                java.lang.String r0 = "videoTexture"
                android.view.TextureView r2 = r7.f73398e0
                kotlin.jvm.internal.l.f(r2, r0)
                com.apple.android.music.mediaapi.models.internals.EditorialCard r7 = r6.f44974Y
                java.lang.String r3 = r7.getCaption()
                com.apple.android.music.mediaapi.models.MediaEntity r7 = r6.f44975Z
                java.lang.String r4 = r7.getId()
                java.lang.String r5 = "PosterItem"
                com.apple.android.music.listennow.ListenNowEpoxyController r0 = r6.f44973X
                com.apple.android.music.figarometrics.events.ComponentRenderEvent r7 = com.apple.android.music.listennow.ListenNowEpoxyController.access$prepareVideoForCard(r0, r1, r2, r3, r4, r5)
                kotlin.jvm.internal.F r6 = r6.f44972W
                r6.f62969a = r7
            L32:
                return
        }

        public final void O(com.airbnb.epoxy.AbstractC3235l.a r2) {
                r1 = this;
                java.lang.String r0 = "vh"
                kotlin.jvm.internal.l.g(r2, r0)
                androidx.databinding.ViewDataBinding r2 = r2.f37500a
                boolean r0 = r2 instanceof p338q8.AbstractC6100re
                if (r0 == 0) goto Le
                q8.re r2 = (p338q8.AbstractC6100re) r2
                goto Lf
            Le:
                r2 = 0
            Lf:
                if (r2 == 0) goto L23
                java.lang.String r0 = "videoTexture"
                android.view.TextureView r2 = r2.f73398e0
                kotlin.jvm.internal.l.f(r2, r0)
                kotlin.jvm.internal.F r0 = r1.f44976a0
                T r0 = r0.f62969a
                com.apple.android.music.figarometrics.events.ComponentRenderEvent r0 = (com.apple.android.music.figarometrics.events.ComponentRenderEvent) r0
                com.apple.android.music.listennow.ListenNowEpoxyController r1 = r1.f44973X
                com.apple.android.music.listennow.ListenNowEpoxyController.access$cleanupVideoForCard(r1, r2, r0)
            L23:
                return
        }

        @Override // com.airbnb.epoxy.AbstractC3235l, com.airbnb.epoxy.AbstractC3245w
        public final /* bridge */ /* synthetic */ void f(com.airbnb.epoxy.AbstractC3243u r1, com.airbnb.epoxy.AbstractC3245w r2) {
                r0 = this;
                com.airbnb.epoxy.l$a r1 = (com.airbnb.epoxy.AbstractC3235l.a) r1
                r0.J(r1, r2)
                return
        }

        @Override // com.airbnb.epoxy.AbstractC3235l, com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
        public final /* bridge */ /* synthetic */ void h(com.airbnb.epoxy.AbstractC3245w r1, java.lang.Object r2) {
                r0 = this;
                com.airbnb.epoxy.l$a r2 = (com.airbnb.epoxy.AbstractC3235l.a) r2
                r0.J(r2, r1)
                return
        }

        @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
        public final /* bridge */ /* synthetic */ void u(java.lang.Object r1) {
                r0 = this;
                com.airbnb.epoxy.l$a r1 = (com.airbnb.epoxy.AbstractC3235l.a) r1
                r0.N(r1)
                return
        }

        @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
        public final /* bridge */ /* synthetic */ void v(java.lang.Object r1) {
                r0 = this;
                com.airbnb.epoxy.l$a r1 = (com.airbnb.epoxy.AbstractC3235l.a) r1
                r0.O(r1)
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$a, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3725a implements androidx.lifecycle.B {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.lifecycle.C f44980a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.listennow.ListenNowEpoxyController f44981b;

        public C3725a(androidx.lifecycle.C r1, com.apple.android.music.listennow.ListenNowEpoxyController r2) {
                r0 = this;
                r0.<init>()
                r0.f44980a = r1
                r0.f44981b = r2
                return
        }

        @androidx.lifecycle.L(androidx.lifecycle.AbstractC2922u.a.ON_STOP)
        public final void executePendingRecommendationsRefresh() {
                r2 = this;
                com.apple.android.music.listennow.ListenNowEpoxyController r2 = r2.f44981b
                java.util.Set r2 = com.apple.android.music.listennow.ListenNowEpoxyController.access$getMRecommendationsToRefresh(r2)
                java.util.Iterator r2 = r2.iterator()
            La:
                boolean r0 = r2.hasNext()
                if (r0 == 0) goto L26
                java.lang.Object r0 = r2.next()
                java.lang.String r0 = (java.lang.String) r0
                com.apple.android.music.listennow.ListenNowEpoxyController.access$getTAG$cp()
                ai.t r1 = com.apple.android.music.listennow.RecommendationHelper.f45194c
                com.apple.android.music.listennow.RecommendationHelper r1 = com.apple.android.music.listennow.RecommendationHelper.b.a()
                r1.c(r0)
                r2.remove()
                goto La
            L26:
                return
        }

        @androidx.lifecycle.L(androidx.lifecycle.AbstractC2922u.a.ON_STOP)
        public final void pauseAllMotion() {
                r0 = this;
                com.apple.android.music.listennow.ListenNowEpoxyController r0 = r0.f44981b
                r0.pauseMotion()
                return
        }

        @androidx.lifecycle.L(androidx.lifecycle.AbstractC2922u.a.ON_DESTROY)
        public final void removeSelf() {
                r1 = this;
                com.apple.android.music.listennow.ListenNowEpoxyController.access$getTAG$cp()
                androidx.lifecycle.C r0 = r1.f44980a
                androidx.lifecycle.u r0 = r0.getLifecycle()
                r0.d(r1)
                com.apple.android.music.listennow.ListenNowEpoxyController r1 = r1.f44981b
                r0 = 0
                com.apple.android.music.listennow.ListenNowEpoxyController.access$setMViewLifecycleOwner$p(r1, r0)
                return
        }

        @androidx.lifecycle.L(androidx.lifecycle.AbstractC2922u.a.ON_START)
        public final void requeryExpiredInflectionPoints() {
                r0 = this;
                com.apple.android.music.listennow.ListenNowEpoxyController.access$getTAG$cp()
                com.apple.android.music.listennow.ListenNowEpoxyController r0 = r0.f44981b
                com.apple.android.music.listennow.ListenNowEpoxyController.access$refreshInflectionPoints(r0)
                return
        }

        @androidx.lifecycle.L(androidx.lifecycle.AbstractC2922u.a.ON_START)
        public final void restartMotionOnVisibleCards() {
                r0 = this;
                com.apple.android.music.listennow.ListenNowEpoxyController r0 = r0.f44981b
                r0.restartMotion()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class a0 implements android.view.View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.listennow.ListenNowEpoxyController f44982a;

        public a0(java.lang.String r1, java.lang.String r2, com.apple.android.music.listennow.ListenNowEpoxyController r3) {
                r0 = this;
                r0.<init>()
                r0.f44982a = r3
                return
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(android.view.View r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, int r9) {
                r0 = this;
                r1.removeOnLayoutChangeListener(r0)
                com.apple.android.music.listennow.ListenNowEpoxyController.access$getTAG$cp()
                com.apple.android.music.listennow.ListenNowEpoxyController r0 = r0.f44982a
                c8.c r0 = com.apple.android.music.listennow.ListenNowEpoxyController.access$getMEpoxyVisRegistry$p(r0)
                r0.a()
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$b, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3726b {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b0 implements android.view.View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ android.view.TextureView.SurfaceTextureListener f44983a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.listennow.ListenNowEpoxyController f44984b;

        public b0(android.view.TextureView.SurfaceTextureListener r1, java.lang.String r2, java.lang.String r3, com.apple.android.music.listennow.ListenNowEpoxyController r4) {
                r0 = this;
                r0.<init>()
                r0.f44983a = r1
                r0.f44984b = r4
                return
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(android.view.View r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, int r9) {
                r0 = this;
                r1.removeOnLayoutChangeListener(r0)
                com.apple.android.music.listennow.ListenNowEpoxyController.access$getTAG$cp()
                android.view.TextureView$SurfaceTextureListener r1 = r0.f44983a
                java.util.Objects.toString(r1)
                com.apple.android.music.listennow.ListenNowEpoxyController r0 = r0.f44984b
                c8.c r0 = com.apple.android.music.listennow.ListenNowEpoxyController.access$getMEpoxyVisRegistry$p(r0)
                r0.a()
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$c, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3727c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f44985a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.String f44986b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.lang.String f44987c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final java.lang.String f44988d;

        public C3727c(java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5) {
                r1 = this;
                java.lang.String r0 = "title"
                kotlin.jvm.internal.l.g(r3, r0)
                java.lang.String r0 = "description"
                kotlin.jvm.internal.l.g(r4, r0)
                java.lang.String r0 = "actionButtonText"
                kotlin.jvm.internal.l.g(r5, r0)
                r1.<init>()
                r1.f44985a = r2
                r1.f44986b = r3
                r1.f44987c = r4
                r1.f44988d = r5
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof com.apple.android.music.listennow.ListenNowEpoxyController.C3727c
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.listennow.ListenNowEpoxyController$c r5 = (com.apple.android.music.listennow.ListenNowEpoxyController.C3727c) r5
                java.lang.String r1 = r5.f44985a
                java.lang.String r3 = r4.f44985a
                boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
                if (r1 != 0) goto L17
                return r2
            L17:
                java.lang.String r1 = r4.f44986b
                java.lang.String r3 = r5.f44986b
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L22
                return r2
            L22:
                java.lang.String r1 = r4.f44987c
                java.lang.String r3 = r5.f44987c
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L2d
                return r2
            L2d:
                java.lang.String r4 = r4.f44988d
                java.lang.String r5 = r5.f44988d
                boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                if (r4 != 0) goto L38
                return r2
            L38:
                return r0
        }

        public final int hashCode() {
                r3 = this;
                java.lang.String r0 = r3.f44985a
                if (r0 != 0) goto L6
                r0 = 0
                goto La
            L6:
                int r0 = r0.hashCode()
            La:
                r1 = 31
                int r0 = r0 * r1
                java.lang.String r2 = r3.f44986b
                int r0 = J3.C.a(r0, r1, r2)
                java.lang.String r2 = r3.f44987c
                int r0 = J3.C.a(r0, r1, r2)
                java.lang.String r3 = r3.f44988d
                int r3 = r3.hashCode()
                int r3 = r3 + r0
                return r3
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "ConcertTooltipConfig(locationCityName="
                r0.<init>(r1)
                java.lang.String r1 = r2.f44985a
                r0.append(r1)
                java.lang.String r1 = ", title="
                r0.append(r1)
                java.lang.String r1 = r2.f44986b
                r0.append(r1)
                java.lang.String r1 = ", description="
                r0.append(r1)
                java.lang.String r1 = r2.f44987c
                r0.append(r1)
                java.lang.String r1 = ", actionButtonText="
                r0.append(r1)
                java.lang.String r2 = r2.f44988d
                java.lang.String r1 = ")"
                java.lang.String r2 = J3.B.a(r0, r2, r1)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c0 implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.listennow.ListenNowEpoxyController f44989a;

        public c0(android.view.TextureView r1, java.lang.String r2, java.lang.String r3, com.apple.android.music.listennow.ListenNowEpoxyController r4) {
                r0 = this;
                r0.<init>()
                r0.f44989a = r4
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r0 = this;
                com.apple.android.music.listennow.ListenNowEpoxyController.access$getTAG$cp()
                com.apple.android.music.listennow.ListenNowEpoxyController r0 = r0.f44989a
                c8.c r0 = com.apple.android.music.listennow.ListenNowEpoxyController.access$getMEpoxyVisRegistry$p(r0)
                r0.a()
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$d, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final enum EnumC3728d extends java.lang.Enum<com.apple.android.music.listennow.ListenNowEpoxyController.EnumC3728d> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.android.music.listennow.ListenNowEpoxyController.EnumC3728d[] $VALUES = null;
        public static final com.apple.android.music.listennow.ListenNowEpoxyController.EnumC3728d END = null;
        public static final com.apple.android.music.listennow.ListenNowEpoxyController.EnumC3728d START = null;

        static {
                com.apple.android.music.listennow.ListenNowEpoxyController$d r0 = new com.apple.android.music.listennow.ListenNowEpoxyController$d
                java.lang.String r1 = "START"
                r2 = 0
                r0.<init>(r1, r2)
                com.apple.android.music.listennow.ListenNowEpoxyController.EnumC3728d.START = r0
                com.apple.android.music.listennow.ListenNowEpoxyController$d r1 = new com.apple.android.music.listennow.ListenNowEpoxyController$d
                java.lang.String r2 = "END"
                r3 = 1
                r1.<init>(r2, r3)
                com.apple.android.music.listennow.ListenNowEpoxyController.EnumC3728d.END = r1
                com.apple.android.music.listennow.ListenNowEpoxyController$d[] r0 = new com.apple.android.music.listennow.ListenNowEpoxyController.EnumC3728d[]{r0, r1}
                com.apple.android.music.listennow.ListenNowEpoxyController.EnumC3728d.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.android.music.listennow.ListenNowEpoxyController.EnumC3728d.$ENTRIES = r0
                return
        }

        public EnumC3728d() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static com.apple.android.music.listennow.ListenNowEpoxyController.EnumC3728d valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.listennow.ListenNowEpoxyController$d> r0 = com.apple.android.music.listennow.ListenNowEpoxyController.EnumC3728d.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.listennow.ListenNowEpoxyController$d r1 = (com.apple.android.music.listennow.ListenNowEpoxyController.EnumC3728d) r1
                return r1
        }

        public static com.apple.android.music.listennow.ListenNowEpoxyController.EnumC3728d[] values() {
                com.apple.android.music.listennow.ListenNowEpoxyController$d[] r0 = com.apple.android.music.listennow.ListenNowEpoxyController.EnumC3728d.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.listennow.ListenNowEpoxyController$d[] r0 = (com.apple.android.music.listennow.ListenNowEpoxyController.EnumC3728d[]) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class d0 extends kotlin.jvm.internal.C5267k implements p308oi.l<java.util.Set<java.lang.String>, kotlin.Unit> {
        @Override // p308oi.l
        public final kotlin.Unit invoke(java.util.Set<java.lang.String> r2) {
                r1 = this;
                java.util.Set r2 = (java.util.Set) r2
                java.lang.String r0 = "p0"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.Object r1 = r1.receiver
                com.apple.android.music.listennow.ListenNowEpoxyController r1 = (com.apple.android.music.listennow.ListenNowEpoxyController) r1
                com.apple.android.music.listennow.ListenNowEpoxyController.access$lookupInflectionPoints(r1, r2)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$e, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3729e extends android.animation.AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ android.view.View f44990a;

        public C3729e(android.view.View r1) {
                r0 = this;
                r0.f44990a = r1
                r0.<init>()
                return
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(android.animation.Animator r2) {
                r1 = this;
                java.lang.String r0 = "animation"
                kotlin.jvm.internal.l.g(r2, r0)
                r2 = 8
                android.view.View r1 = r1.f44990a
                r1.setVisibility(r2)
                r2 = 1065353216(0x3f800000, float:1.0)
                r1.setScaleX(r2)
                r1.setScaleY(r2)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e0 extends Sh.a<com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f44991b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.listennow.ListenNowEpoxyController f44992c;

        public e0(com.apple.android.music.listennow.ListenNowEpoxyController r1) {
                r0 = this;
                r0.f44992c = r1
                r0.<init>()
                return
        }

        @Override // p522zh.k
        public final void b() {
                r0 = this;
                boolean r0 = r0.f44991b
                if (r0 != 0) goto L7
                com.apple.android.music.listennow.ListenNowEpoxyController.access$getTAG$cp()
            L7:
                return
        }

        @Override // p522zh.k
        public final void c(java.lang.Object r2) {
                r1 = this;
                com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r2 = (com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState) r2
                java.lang.String r0 = "state"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r0 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.INITIALIZED
                if (r2 != r0) goto L1e
                r2 = 1
                r1.f44991b = r2
                com.apple.android.music.listennow.ListenNowEpoxyController.access$getTAG$cp()
                com.apple.android.music.listennow.ListenNowEpoxyController r2 = r1.f44992c
                com.apple.android.music.listennow.ListenNowViewModel r2 = com.apple.android.music.listennow.ListenNowEpoxyController.access$getMViewModel$p(r2)
                r0 = 0
                r2.loadRecommendations(r0)
                r1.dispose()
            L1e:
                return
        }

        @Override // p522zh.k
        public final void onError(java.lang.Throwable r1) {
                r0 = this;
                java.lang.String r0 = "e"
                kotlin.jvm.internal.l.g(r1, r0)
                com.apple.android.music.listennow.ListenNowEpoxyController.access$getTAG$cp()
                r1.getMessage()
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$f, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3730f extends android.animation.AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ android.view.View f44993a;

        public C3730f(android.view.View r1) {
                r0 = this;
                r0.f44993a = r1
                r0.<init>()
                return
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(android.animation.Animator r2) {
                r1 = this;
                java.lang.String r0 = "animation"
                kotlin.jvm.internal.l.g(r2, r0)
                r2 = 8
                android.view.View r1 = r1.f44993a
                r1.setVisibility(r2)
                r2 = 1065353216(0x3f800000, float:1.0)
                r1.setScaleX(r2)
                r1.setScaleY(r2)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f0 implements android.view.View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.listennow.ListenNowEpoxyController f44994a;

        public f0(com.apple.android.music.listennow.ListenNowEpoxyController r1) {
                r0 = this;
                r0.<init>()
                r0.f44994a = r1
                return
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(android.view.View r2) {
                r1 = this;
                java.lang.String r0 = "v"
                kotlin.jvm.internal.l.g(r2, r0)
                boolean r0 = r2 instanceof androidx.recyclerview.widget.RecyclerView
                if (r0 == 0) goto L1e
                com.apple.android.music.listennow.ListenNowEpoxyController r1 = r1.f44994a
                N8.d r0 = r1.getImpressionLogger()
                if (r0 == 0) goto L17
                androidx.recyclerview.widget.RecyclerView r2 = (androidx.recyclerview.widget.RecyclerView) r2
                r0.a(r2)
                return
            L17:
                java.util.Set r1 = com.apple.android.music.listennow.ListenNowEpoxyController.access$getMImpressionRecyclerViews(r1)
                r1.add(r2)
            L1e:
                return
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(android.view.View r2) {
                r1 = this;
                java.lang.String r0 = "v"
                kotlin.jvm.internal.l.g(r2, r0)
                boolean r0 = r2 instanceof androidx.recyclerview.widget.RecyclerView
                if (r0 == 0) goto L1e
                com.apple.android.music.listennow.ListenNowEpoxyController r1 = r1.f44994a
                N8.d r0 = r1.getImpressionLogger()
                if (r0 == 0) goto L17
                androidx.recyclerview.widget.RecyclerView r2 = (androidx.recyclerview.widget.RecyclerView) r2
                r0.m(r2)
                return
            L17:
                java.util.Set r1 = com.apple.android.music.listennow.ListenNowEpoxyController.access$getMImpressionRecyclerViews(r1)
                r1.remove(r2)
            L1e:
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$g, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3731g extends android.animation.AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ android.view.View f44995a;

        public C3731g(android.view.View r1) {
                r0 = this;
                r0.f44995a = r1
                r0.<init>()
                return
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(android.animation.Animator r2) {
                r1 = this;
                java.lang.String r0 = "animation"
                kotlin.jvm.internal.l.g(r2, r0)
                android.view.View r1 = r1.f44995a
                r2 = 0
                r1.setVisibility(r2)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g0 implements java.util.Comparator<p020ai.u<? extends java.lang.String, ? extends com.apple.android.music.listennow.ListenNowEpoxyController.EnumC3728d, ? extends java.util.Date>> {
        @Override // java.util.Comparator
        public final int compare(p020ai.u<? extends java.lang.String, ? extends com.apple.android.music.listennow.ListenNowEpoxyController.EnumC3728d, ? extends java.util.Date> r1, p020ai.u<? extends java.lang.String, ? extends com.apple.android.music.listennow.ListenNowEpoxyController.EnumC3728d, ? extends java.util.Date> r2) {
                r0 = this;
                ai.u r1 = (p020ai.u) r1
                ai.u r2 = (p020ai.u) r2
                if (r1 != 0) goto La
                if (r2 != 0) goto La
                r0 = 0
                return r0
            La:
                if (r1 != 0) goto Le
                r0 = -1
                return r0
            Le:
                if (r2 != 0) goto L12
                r0 = 1
                return r0
            L12:
                C r0 = r1.f29121c
                java.util.Date r0 = (java.util.Date) r0
                C r1 = r2.f29121c
                java.util.Date r1 = (java.util.Date) r1
                int r0 = r0.compareTo(r1)
                return r0
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$h, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3732h extends android.animation.AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ android.view.View f44996a;

        public C3732h(android.view.View r1) {
                r0 = this;
                r0.f44996a = r1
                r0.<init>()
                return
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(android.animation.Animator r2) {
                r1 = this;
                java.lang.String r0 = "animation"
                kotlin.jvm.internal.l.g(r2, r0)
                r2 = 8
                android.view.View r1 = r1.f44996a
                r1.setVisibility(r2)
                r2 = 0
                r1.setRotationX(r2)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h0 implements com.airbnb.epoxy.c0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.listennow.ListenNowEpoxyController f44997a;

        public h0(com.apple.android.music.listennow.ListenNowEpoxyController r1) {
                r0 = this;
                r0.<init>()
                r0.f44997a = r1
                return
        }

        @Override // com.airbnb.epoxy.c0
        public final void a(com.airbnb.epoxy.C3238o r7) {
                r6 = this;
                java.lang.String r0 = "result"
                kotlin.jvm.internal.l.g(r7, r0)
                com.apple.android.music.listennow.ListenNowEpoxyController r6 = r6.f44997a
                java.util.Map r7 = com.apple.android.music.listennow.ListenNowEpoxyController.access$getDuplicateIds$p(r6)
                r7.clear()
                com.apple.android.music.listennow.ListenNowEpoxyController.access$getTAG$cp()
                java.util.Set r7 = com.apple.android.music.listennow.ListenNowEpoxyController.access$getMInflectionPtsLookupIds$p(r6)
                r7.size()
                java.util.Set r7 = com.apple.android.music.listennow.ListenNowEpoxyController.access$getMInflectionPtsLookupIds$p(r6)
                r0 = r7
                java.lang.Iterable r0 = (java.lang.Iterable) r0
                r3 = 0
                r4 = 0
                r1 = 0
                r2 = 0
                r5 = 63
                p042bi.v.j0(r0, r1, r2, r3, r4, r5)
                oi.l r7 = com.apple.android.music.listennow.ListenNowEpoxyController.access$getDebouncedLookupInflectionPoints(r6)
                java.util.Set r0 = com.apple.android.music.listennow.ListenNowEpoxyController.access$getMInflectionPtsLookupIds$p(r6)
                r7.invoke(r0)
                androidx.lifecycle.MutableLiveData r7 = com.apple.android.music.listennow.ListenNowEpoxyController.access$getMUpcomingEventsLiveData(r6)
                java.util.TreeSet r6 = com.apple.android.music.listennow.ListenNowEpoxyController.access$getMUpcomingLiveEvents$p(r6)
                r7.setValue(r6)
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$i, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3733i extends android.animation.AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ android.widget.TextView f44998a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f44999b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ float f45000c;

        public C3733i(float r1, android.widget.TextView r2, java.lang.String r3) {
                r0 = this;
                r0.f44998a = r2
                r0.f44999b = r3
                r0.f45000c = r1
                r0.<init>()
                return
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(android.animation.Animator r3) {
                r2 = this;
                java.lang.String r0 = "animation"
                kotlin.jvm.internal.l.g(r3, r0)
                android.widget.TextView r3 = r2.f44998a
                java.lang.String r0 = r2.f44999b
                r3.setText(r0)
                r0 = 0
                int r1 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r0)
                int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r0)
                r3.measure(r1, r0)
                int r0 = r3.getWidth()
                float r0 = (float) r0
                r1 = 1073741824(0x40000000, float:2.0)
                float r0 = r0 / r1
                r3.setPivotX(r0)
                float r2 = r2.f45000c
                float r2 = r2 / r1
                r3.setPivotY(r2)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i0 implements android.view.View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ android.view.TextureView f45001a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Y7.d f45002b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ U5.G f45003c;

        public i0(android.view.TextureView r1, Y7.d r2, U5.G r3) {
                r0 = this;
                r0.<init>()
                r0.f45001a = r1
                r0.f45002b = r2
                r0.f45003c = r3
                return
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(android.view.View r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, int r9) {
                r0 = this;
                r1.removeOnLayoutChangeListener(r0)
                android.view.TextureView r2 = r0.f45001a
                android.view.TextureView$SurfaceTextureListener r2 = r2.getSurfaceTextureListener()
                Y7.d r3 = r0.f45002b
                if (r2 != r3) goto L12
                U5.G r0 = r0.f45003c
                r0.invoke(r1)
            L12:
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$j, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3734j extends android.animation.AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ android.widget.TextView f45004a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f45005b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ float f45006c;

        public C3734j(float r1, android.widget.TextView r2, java.lang.String r3) {
                r0 = this;
                r0.f45004a = r2
                r0.f45005b = r3
                r0.f45006c = r1
                r0.<init>()
                return
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(android.animation.Animator r3) {
                r2 = this;
                java.lang.String r0 = "animation"
                kotlin.jvm.internal.l.g(r3, r0)
                android.widget.TextView r3 = r2.f45004a
                java.lang.String r0 = r2.f45005b
                r3.setText(r0)
                r0 = 0
                int r1 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r0)
                int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r0)
                r3.measure(r1, r0)
                int r0 = r3.getMeasuredWidth()
                float r0 = (float) r0
                r1 = 1073741824(0x40000000, float:2.0)
                float r0 = r0 / r1
                r3.setPivotX(r0)
                float r2 = r2.f45006c
                float r2 = r2 / r1
                r3.setPivotY(r2)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j0 extends com.apple.android.music.r1 {

        /* JADX INFO: renamed from: W, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<com.airbnb.epoxy.AbstractC3235l.a, kotlin.Unit> f45007W;

        /* JADX INFO: renamed from: X, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<com.airbnb.epoxy.AbstractC3235l.a, kotlin.Unit> f45008X;

        /* JADX INFO: renamed from: Y, reason: collision with root package name */
        public final /* synthetic */ p308oi.q<com.airbnb.epoxy.AbstractC3245w<?>, com.airbnb.epoxy.AbstractC3235l.a, com.airbnb.epoxy.AbstractC3245w<?>, kotlin.Unit> f45009Y;

        public j0(p308oi.l<? super com.airbnb.epoxy.AbstractC3235l.a, kotlin.Unit> r1, p308oi.l<? super com.airbnb.epoxy.AbstractC3235l.a, kotlin.Unit> r2, p308oi.q<? super com.airbnb.epoxy.AbstractC3245w<?>, ? super com.airbnb.epoxy.AbstractC3235l.a, ? super com.airbnb.epoxy.AbstractC3245w<?>, kotlin.Unit> r3) {
                r0 = this;
                r0.f45007W = r1
                r0.f45008X = r2
                r0.f45009Y = r3
                r0.<init>()
                return
        }

        @Override // com.airbnb.epoxy.D
        public final void E(com.airbnb.epoxy.AbstractC3243u r2) {
                r1 = this;
                com.airbnb.epoxy.l$a r2 = (com.airbnb.epoxy.AbstractC3235l.a) r2
                java.lang.String r0 = "vh"
                kotlin.jvm.internal.l.g(r2, r0)
                oi.l<com.airbnb.epoxy.l$a, kotlin.Unit> r1 = r1.f45007W
                r1.invoke(r2)
                return
        }

        @Override // com.airbnb.epoxy.D
        public final void F(com.airbnb.epoxy.AbstractC3243u r2) {
                r1 = this;
                com.airbnb.epoxy.l$a r2 = (com.airbnb.epoxy.AbstractC3235l.a) r2
                java.lang.String r0 = "vh"
                kotlin.jvm.internal.l.g(r2, r0)
                oi.l<com.airbnb.epoxy.l$a, kotlin.Unit> r1 = r1.f45008X
                r1.invoke(r2)
                return
        }

        @Override // com.airbnb.epoxy.AbstractC3235l
        public final void J(com.airbnb.epoxy.AbstractC3235l.a r2, com.airbnb.epoxy.AbstractC3245w<?> r3) {
                r1 = this;
                java.lang.String r0 = "holder"
                kotlin.jvm.internal.l.g(r2, r0)
                super.J(r2, r3)
                oi.q<com.airbnb.epoxy.w<?>, com.airbnb.epoxy.l$a, com.airbnb.epoxy.w<?>, kotlin.Unit> r0 = r1.f45009Y
                r0.invoke(r1, r2, r3)
                return
        }

        @Override // com.airbnb.epoxy.AbstractC3235l, com.airbnb.epoxy.AbstractC3245w
        public final /* bridge */ /* synthetic */ void f(com.airbnb.epoxy.AbstractC3243u r1, com.airbnb.epoxy.AbstractC3245w r2) {
                r0 = this;
                com.airbnb.epoxy.l$a r1 = (com.airbnb.epoxy.AbstractC3235l.a) r1
                r0.J(r1, r2)
                return
        }

        @Override // com.airbnb.epoxy.AbstractC3235l, com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
        public final /* bridge */ /* synthetic */ void h(com.airbnb.epoxy.AbstractC3245w r1, java.lang.Object r2) {
                r0 = this;
                com.airbnb.epoxy.l$a r2 = (com.airbnb.epoxy.AbstractC3235l.a) r2
                r0.J(r2, r1)
                return
        }

        @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
        public final void u(java.lang.Object r2) {
                r1 = this;
                com.airbnb.epoxy.l$a r2 = (com.airbnb.epoxy.AbstractC3235l.a) r2
                java.lang.String r0 = "vh"
                kotlin.jvm.internal.l.g(r2, r0)
                oi.l<com.airbnb.epoxy.l$a, kotlin.Unit> r1 = r1.f45007W
                r1.invoke(r2)
                return
        }

        @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
        public final void v(java.lang.Object r2) {
                r1 = this;
                com.airbnb.epoxy.l$a r2 = (com.airbnb.epoxy.AbstractC3235l.a) r2
                java.lang.String r0 = "vh"
                kotlin.jvm.internal.l.g(r2, r0)
                oi.l<com.airbnb.epoxy.l$a, kotlin.Unit> r1 = r1.f45008X
                r1.invoke(r2)
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$k, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3735k extends android.animation.AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ android.widget.TextView f45010a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ float f45011b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f45012c;

        public C3735k(float r1, android.widget.TextView r2, java.lang.String r3) {
                r0 = this;
                r0.f45010a = r2
                r0.f45011b = r1
                r0.f45012c = r3
                r0.<init>()
                return
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(android.animation.Animator r2) {
                r1 = this;
                java.lang.String r0 = "animation"
                kotlin.jvm.internal.l.g(r2, r0)
                android.widget.TextView r2 = r1.f45010a
                float r0 = r1.f45011b
                r2.setPivotY(r0)
                java.lang.String r1 = r1.f45012c
                r2.setText(r1)
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$l, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3736l extends android.animation.AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ android.widget.TextView f45013a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f45014b;

        public C3736l(android.widget.TextView r1, java.lang.String r2) {
                r0 = this;
                r0.f45013a = r1
                r0.f45014b = r2
                r0.<init>()
                return
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(android.animation.Animator r2) {
                r1 = this;
                java.lang.String r0 = "animation"
                kotlin.jvm.internal.l.g(r2, r0)
                r2 = 0
                android.widget.TextView r0 = r1.f45013a
                r0.setPivotY(r2)
                java.lang.String r1 = r1.f45014b
                r0.setText(r1)
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$m, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3737m implements com.airbnb.epoxy.b0<com.apple.android.music.v1, com.airbnb.epoxy.AbstractC3235l.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.lang.Integer f45015a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public java.lang.Integer f45016b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f45017c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.Recommendation f45018d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.listennow.ListenNowEpoxyController f45019e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.S0 f45020f;

        public C3737m(com.apple.android.music.mediaapi.models.MediaEntity r1, com.apple.android.music.mediaapi.models.Recommendation r2, com.apple.android.music.listennow.ListenNowEpoxyController r3, com.apple.android.music.common.S0 r4) {
                r0 = this;
                r0.<init>()
                r0.f45017c = r1
                r0.f45018d = r2
                r0.f45019e = r3
                r0.f45020f = r4
                return
        }

        public final void a(p338q8.Me r3) {
                r2 = this;
                java.lang.Integer r0 = r2.f45015a
                if (r0 == 0) goto L1e
                int r0 = r0.intValue()
                r1 = 1
                if (r0 <= r1) goto L18
                java.lang.String r0 = r3.f70593j0
                if (r0 == 0) goto L15
                boolean r0 = Gj.A.Q(r0)
                if (r0 == 0) goto L18
            L15:
                r0 = 8
                goto L19
            L18:
                r0 = 0
            L19:
                com.apple.android.music.common.views.CustomTextView r3 = r3.f70585b0
                r3.setVisibility(r0)
            L1e:
                r3 = 0
                r2.f45015a = r3
                r2.f45016b = r3
                return
        }

        @Override // com.airbnb.epoxy.b0
        public final void onModelBound(com.airbnb.epoxy.AbstractC3245w r10, com.airbnb.epoxy.AbstractC3235l.a r11, int r12) {
                r9 = this;
                com.apple.android.music.v1 r10 = (com.apple.android.music.v1) r10
                com.airbnb.epoxy.l$a r11 = (com.airbnb.epoxy.AbstractC3235l.a) r11
                r10 = 0
                if (r11 == 0) goto La
                androidx.databinding.ViewDataBinding r11 = r11.f37500a
                goto Lb
            La:
                r11 = r10
            Lb:
                boolean r0 = r11 instanceof p338q8.Me
                if (r0 == 0) goto L12
                r10 = r11
                q8.Me r10 = (p338q8.Me) r10
            L12:
                if (r10 == 0) goto L8a
                S5.h r11 = new S5.h
                r0 = 2
                r11.<init>(r9, r0, r10)
                com.apple.android.music.common.views.CustomTextView r0 = r10.f70587d0
                r0.post(r11)
                com.apple.android.music.listennow.k r11 = new com.apple.android.music.listennow.k
                r0 = 0
                r11.<init>(r9, r0, r10)
                com.apple.android.music.common.views.CustomTextView r0 = r10.f70585b0
                r0.post(r11)
                androidx.constraintlayout.widget.ConstraintLayout r11 = r10.f70586c0
                android.view.ViewGroup$LayoutParams r0 = r11.getLayoutParams()
                com.apple.android.music.listennow.ListenNowEpoxyController r1 = r9.f45019e
                android.content.Context r2 = com.apple.android.music.listennow.ListenNowEpoxyController.access$getMCtx$p(r1)
                android.content.res.Resources r2 = r2.getResources()
                r3 = 2131427342(0x7f0b000e, float:1.8476298E38)
                int r2 = r2.getInteger(r3)
                r0.height = r2
                r11.setLayoutParams(r0)
                com.apple.android.music.listennow.l r0 = new com.apple.android.music.listennow.l
                com.apple.android.music.mediaapi.models.MediaEntity r2 = r9.f45017c
                com.apple.android.music.common.S0 r3 = r9.f45020f
                r0.<init>(r3, r2, r12)
                r11.setOnClickListener(r0)
                X8.S r0 = new X8.S
                r4 = 2
                r0.<init>(r3, r2, r12, r4)
                r11.setOnLongClickListener(r0)
                com.apple.android.music.mediaapi.models.Recommendation r9 = r9.f45018d
                java.lang.String r6 = r9.getId()
                java.lang.String r5 = "ShelfItem"
                r8 = 96
                android.view.View r3 = r10.f30564d
                r7 = 0
                r4 = r12
                N8.c$b r11 = com.apple.android.music.metrics.c.c(r2, r3, r4, r5, r6, r7, r8)
                N8.d r12 = r1.getImpressionLogger()
                if (r12 == 0) goto L7e
                N8.c r11 = r11.a()
                java.lang.String r9 = r9.getId()
                r12.k(r11, r9)
            L7e:
                java.lang.Integer r9 = java.lang.Integer.valueOf(r4)
                android.view.View r10 = r10.f30564d
                r11 = 2131363718(0x7f0a0786, float:1.8347253E38)
                r10.setTag(r11, r9)
            L8a:
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$n, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3738n extends p054c8.a {

        /* JADX INFO: renamed from: X, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.listennow.ListenNowEpoxyController f45021X;

        public C3738n(com.apple.android.music.listennow.ListenNowEpoxyController r1) {
                r0 = this;
                r0.f45021X = r1
                r0.<init>()
                return
        }

        @Override // com.airbnb.epoxy.AbstractC3245w
        public final void u(com.apple.android.music.common.recyclerview.AbsolutePeekCarousel r2) {
                r1 = this;
                com.apple.android.music.common.recyclerview.AbsolutePeekCarousel r2 = (com.apple.android.music.common.recyclerview.AbsolutePeekCarousel) r2
                java.lang.String r0 = "view"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.android.music.listennow.ListenNowEpoxyController r1 = r1.f45021X
                N8.d r0 = r1.getImpressionLogger()
                if (r0 == 0) goto L13
                r0.a(r2)
                return
            L13:
                java.util.Set r1 = com.apple.android.music.listennow.ListenNowEpoxyController.access$getMImpressionRecyclerViews(r1)
                r1.add(r2)
                return
        }

        @Override // com.airbnb.epoxy.AbstractC3245w
        public final void v(com.apple.android.music.common.recyclerview.AbsolutePeekCarousel r2) {
                r1 = this;
                com.apple.android.music.common.recyclerview.AbsolutePeekCarousel r2 = (com.apple.android.music.common.recyclerview.AbsolutePeekCarousel) r2
                java.lang.String r0 = "view"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.android.music.listennow.ListenNowEpoxyController r1 = r1.f45021X
                N8.d r0 = r1.getImpressionLogger()
                if (r0 == 0) goto L13
                r0.m(r2)
                return
            L13:
                java.util.Set r1 = com.apple.android.music.listennow.ListenNowEpoxyController.access$getMImpressionRecyclerViews(r1)
                r1.remove(r2)
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$o, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3739o implements com.airbnb.epoxy.b0<com.apple.android.music.O, com.airbnb.epoxy.AbstractC3235l.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.listennow.ListenNowEpoxyController f45022a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.Recommendation f45023b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f45024c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ N8.c.b f45025d;

        public C3739o(com.apple.android.music.listennow.ListenNowEpoxyController r1, com.apple.android.music.mediaapi.models.Recommendation r2, int r3, N8.c.b r4) {
                r0 = this;
                r0.<init>()
                r0.f45022a = r1
                r0.f45023b = r2
                r0.f45024c = r3
                r0.f45025d = r4
                return
        }

        @Override // com.airbnb.epoxy.b0
        public final void onModelBound(com.airbnb.epoxy.AbstractC3245w r2, com.airbnb.epoxy.AbstractC3235l.a r3, int r4) {
                r1 = this;
                com.apple.android.music.O r2 = (com.apple.android.music.O) r2
                com.airbnb.epoxy.l$a r3 = (com.airbnb.epoxy.AbstractC3235l.a) r3
                r2 = 0
                if (r3 == 0) goto La
                androidx.databinding.ViewDataBinding r3 = r3.f37500a
                goto Lb
            La:
                r3 = r2
            Lb:
                boolean r4 = r3 instanceof p338q8.AbstractC5801a2
                if (r4 == 0) goto L12
                r2 = r3
                q8.a2 r2 = (p338q8.AbstractC5801a2) r2
            L12:
                com.apple.android.music.listennow.ListenNowEpoxyController r3 = r1.f45022a
                if (r2 == 0) goto L2c
                D9.b r4 = new D9.b
                r0 = 3
                r4.<init>(r3, r0)
                com.apple.android.music.common.views.CustomTextButton r0 = r2.f71800b0
                r0.setOnClickListener(r4)
                com.apple.android.music.listennow.m r4 = new com.apple.android.music.listennow.m
                r0 = 0
                r4.<init>(r3, r0)
                android.widget.ImageView r2 = r2.f71801c0
                r2.setOnClickListener(r4)
            L2c:
                com.apple.android.music.mediaapi.models.Recommendation r2 = r1.f45023b
                int r4 = r1.f45024c
                N8.c$b r1 = r1.f45025d
                com.apple.android.music.listennow.ListenNowEpoxyController.access$logRecommendationImpression(r3, r2, r4, r1)
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$p, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3740p implements com.apple.android.music.common.R0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.listennow.ListenNowEpoxyController f45026a;

        public C3740p(com.apple.android.music.listennow.ListenNowEpoxyController r1) {
                r0 = this;
                r0.<init>()
                r0.f45026a = r1
                return
        }

        @Override // com.apple.android.music.common.R0.a
        public final com.apple.android.music.player.fragment.PlayerMainFragment.l c() {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.common.R0.a
        public final void k(int r1, com.apple.android.music.model.CollectionItemView r2) {
                r0 = this;
                boolean r1 = r2 instanceof p013ab.d
                if (r1 == 0) goto L11
                r1 = 1
                p202ja.T0.k(r1)
                com.apple.android.music.listennow.ListenNowEpoxyController r0 = r0.f45026a
                com.apple.android.music.listennow.ListenNowViewModel r0 = com.apple.android.music.listennow.ListenNowEpoxyController.access$getMViewModel$p(r0)
                r0.notifyRecommendationsUpdated()
            L11:
                return
        }

        @Override // com.apple.android.music.common.R0.a
        public final void o(int r1, com.apple.android.music.model.CollectionItemView r2) {
                r0 = this;
                return
        }

        @Override // com.apple.android.music.common.R0.a
        public final boolean r() {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.common.R0.a
        public final boolean v() {
                r0 = this;
                r0 = 0
                return r0
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$q, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3741q implements com.airbnb.epoxy.b0<com.apple.android.music.K1, com.airbnb.epoxy.AbstractC3235l.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f45027a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f45028b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.Recommendation f45029c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.listennow.ListenNowEpoxyController f45030d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.S0 f45031e;

        public C3741q(com.apple.android.music.mediaapi.models.MediaEntity r1, int r2, com.apple.android.music.mediaapi.models.Recommendation r3, com.apple.android.music.listennow.ListenNowEpoxyController r4, com.apple.android.music.common.S0 r5) {
                r0 = this;
                r0.<init>()
                r0.f45027a = r1
                r0.f45028b = r2
                r0.f45029c = r3
                r0.f45030d = r4
                r0.f45031e = r5
                return
        }

        @Override // com.airbnb.epoxy.b0
        public final void onModelBound(com.airbnb.epoxy.AbstractC3245w r9, com.airbnb.epoxy.AbstractC3235l.a r10, int r11) {
                r8 = this;
                com.apple.android.music.K1 r9 = (com.apple.android.music.K1) r9
                com.airbnb.epoxy.l$a r10 = (com.airbnb.epoxy.AbstractC3235l.a) r10
                r9 = 0
                if (r10 == 0) goto La
                androidx.databinding.ViewDataBinding r10 = r10.f37500a
                goto Lb
            La:
                r10 = r9
            Lb:
                boolean r0 = r10 instanceof p338q8.Tf
                if (r0 == 0) goto L12
                r9 = r10
                q8.Tf r9 = (p338q8.Tf) r9
            L12:
                if (r9 == 0) goto L58
                com.apple.android.music.listennow.n r10 = new com.apple.android.music.listennow.n
                com.apple.android.music.common.S0 r0 = r8.f45031e
                com.apple.android.music.mediaapi.models.MediaEntity r1 = r8.f45027a
                r10.<init>(r0, r1, r11)
                com.apple.android.music.common.views.CustomTextButton r2 = r9.f71202X
                r2.setOnClickListener(r10)
                com.apple.android.music.listennow.o r10 = new com.apple.android.music.listennow.o
                r10.<init>(r0, r1, r11)
                android.widget.ImageView r11 = r9.f71204Z
                r11.setOnClickListener(r10)
                com.apple.android.music.mediaapi.models.Recommendation r10 = r8.f45029c
                java.lang.String r5 = r10.getId()
                java.lang.String r4 = "EditorialHero"
                r7 = 96
                android.view.View r2 = r9.f30564d
                int r3 = r8.f45028b
                r6 = 0
                N8.c$b r9 = com.apple.android.music.metrics.c.c(r1, r2, r3, r4, r5, r6, r7)
                java.lang.String r11 = r10.getRecommendationId()
                r9.f13245n = r11
                com.apple.android.music.listennow.ListenNowEpoxyController r8 = r8.f45030d
                N8.d r8 = r8.getImpressionLogger()
                if (r8 == 0) goto L58
                N8.c r9 = r9.a()
                java.lang.String r10 = r10.getId()
                r8.k(r9, r10)
            L58:
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$r, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3742r implements com.airbnb.epoxy.i0<com.apple.android.music.K1, com.airbnb.epoxy.AbstractC3235l.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f45032a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.listennow.ListenNowEpoxyController f45033b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.Recommendation f45034c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f45035d;

        public C3742r(com.apple.android.music.mediaapi.models.MediaEntity r1, com.apple.android.music.listennow.ListenNowEpoxyController r2, com.apple.android.music.mediaapi.models.Recommendation r3, int r4) {
                r0 = this;
                r0.<init>()
                r0.f45032a = r1
                r0.f45033b = r2
                r0.f45034c = r3
                r0.f45035d = r4
                return
        }

        @Override // com.airbnb.epoxy.i0
        public final void g(com.airbnb.epoxy.AbstractC3245w r10, com.airbnb.epoxy.AbstractC3235l.a r11, int r12) {
                r9 = this;
                com.apple.android.music.K1 r10 = (com.apple.android.music.K1) r10
                com.airbnb.epoxy.l$a r11 = (com.airbnb.epoxy.AbstractC3235l.a) r11
                r10 = 0
                if (r11 == 0) goto La
                androidx.databinding.ViewDataBinding r11 = r11.f37500a
                goto Lb
            La:
                r11 = r10
            Lb:
                boolean r0 = r11 instanceof p338q8.Tf
                if (r0 == 0) goto L12
                q8.Tf r11 = (p338q8.Tf) r11
                goto L13
            L12:
                r11 = r10
            L13:
                if (r11 == 0) goto L74
                com.apple.android.music.listennow.ListenNowEpoxyController.access$getTAG$cp()
                com.apple.android.music.mediaapi.models.MediaEntity r0 = r9.f45032a
                r0.getTitle()
                r0.getId()
                com.apple.android.music.listennow.ListenNowEpoxyController r7 = r9.f45033b
                com.apple.android.music.mediaapi.models.Recommendation r8 = r9.f45034c
                if (r12 == 0) goto L38
                r9 = 1
                if (r12 == r9) goto L2a
                goto L74
            L2a:
                N8.d r9 = r7.getImpressionLogger()
                if (r9 == 0) goto L74
                java.lang.String r10 = r8.getId()
                r9.i(r0, r10)
                return
            L38:
                N8.d r12 = r7.getImpressionLogger()
                if (r12 == 0) goto L46
                java.lang.String r10 = r8.getId()
                N8.c r10 = r12.d(r0, r10)
            L46:
                if (r10 != 0) goto L71
                java.lang.String r4 = r8.getId()
                java.lang.String r3 = "EditorialHero"
                r6 = 96
                android.view.View r1 = r11.f30564d
                int r2 = r9.f45035d
                r5 = 0
                N8.c$b r9 = com.apple.android.music.metrics.c.c(r0, r1, r2, r3, r4, r5, r6)
                java.lang.String r10 = r8.getRecommendationId()
                r9.f13245n = r10
                N8.d r10 = r7.getImpressionLogger()
                if (r10 == 0) goto L74
                N8.c r9 = r9.a()
                java.lang.String r11 = r8.getId()
                r10.k(r9, r11)
                return
            L71:
                r10.a()
            L74:
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$s, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3743s implements com.airbnb.epoxy.b0<com.apple.android.music.C3610j0, com.airbnb.epoxy.AbstractC3235l.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.S0 f45036a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.model.BaseCollectionItemView f45037b;

        public C3743s(com.apple.android.music.common.S0 r1, com.apple.android.music.model.BaseCollectionItemView r2) {
                r0 = this;
                r0.<init>()
                r0.f45036a = r1
                r0.f45037b = r2
                return
        }

        @Override // com.airbnb.epoxy.b0
        public final void onModelBound(com.airbnb.epoxy.AbstractC3245w r1, com.airbnb.epoxy.AbstractC3235l.a r2, int r3) {
                r0 = this;
                com.apple.android.music.j0 r1 = (com.apple.android.music.C3610j0) r1
                com.airbnb.epoxy.l$a r2 = (com.airbnb.epoxy.AbstractC3235l.a) r2
                r1 = 0
                if (r2 == 0) goto La
                androidx.databinding.ViewDataBinding r2 = r2.f37500a
                goto Lb
            La:
                r2 = r1
            Lb:
                boolean r3 = r2 instanceof p338q8.AbstractC5908g7
                if (r3 == 0) goto L12
                r1 = r2
                q8.g7 r1 = (p338q8.AbstractC5908g7) r1
            L12:
                if (r1 == 0) goto L22
                com.apple.android.music.listennow.p r2 = new com.apple.android.music.listennow.p
                com.apple.android.music.model.BaseCollectionItemView r3 = r0.f45037b
                com.apple.android.music.common.S0 r0 = r0.f45036a
                r2.<init>(r0, r3)
                android.widget.LinearLayout r0 = r1.f72423X
                r0.setOnClickListener(r2)
            L22:
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$t, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3744t implements com.airbnb.epoxy.b0<com.apple.android.music.C4193x0, com.airbnb.epoxy.AbstractC3235l.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.listennow.ListenNowEpoxyController f45038a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.SocialProfile f45039b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ boolean f45040c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.S0 f45041d;

        public C3744t(com.apple.android.music.listennow.ListenNowEpoxyController r1, com.apple.android.music.mediaapi.models.SocialProfile r2, boolean r3, com.apple.android.music.common.S0 r4) {
                r0 = this;
                r0.<init>()
                r0.f45038a = r1
                r0.f45039b = r2
                r0.f45040c = r3
                r0.f45041d = r4
                return
        }

        @Override // com.airbnb.epoxy.b0
        public final void onModelBound(com.airbnb.epoxy.AbstractC3245w r3, com.airbnb.epoxy.AbstractC3235l.a r4, int r5) {
                r2 = this;
                com.apple.android.music.x0 r3 = (com.apple.android.music.C4193x0) r3
                com.airbnb.epoxy.l$a r4 = (com.airbnb.epoxy.AbstractC3235l.a) r4
                r3 = 0
                if (r4 == 0) goto La
                androidx.databinding.ViewDataBinding r4 = r4.f37500a
                goto Lb
            La:
                r4 = r3
            Lb:
                boolean r5 = r4 instanceof p338q8.S8
                if (r5 == 0) goto L12
                r3 = r4
                q8.S8 r3 = (p338q8.S8) r3
            L12:
                if (r3 == 0) goto L6c
                com.apple.android.music.listennow.ListenNowEpoxyController r4 = r2.f45038a
                com.apple.android.music.listennow.ListenNowEpoxyController.access$getMCtx$p(r4)
                boolean r4 = Xa.c.e()
                if (r4 == 0) goto L3a
                com.apple.android.music.mediaapi.models.SocialProfile r4 = r2.f45039b
                if (r4 == 0) goto L3a
                com.apple.android.music.listennow.q r5 = new com.apple.android.music.listennow.q
                com.apple.android.music.common.S0 r0 = r2.f45041d
                r1 = 0
                r5.<init>(r0, r4, r1)
                com.apple.android.music.common.CustomImageView r1 = r3.f71091a0
                r1.setOnClickListener(r5)
                com.apple.android.music.listennow.r r5 = new com.apple.android.music.listennow.r
                r5.<init>(r0, r4)
                com.apple.android.music.common.views.Monogram r4 = r3.f71092b0
                r4.setOnClickListener(r5)
            L3a:
                boolean r2 = r2.f45040c
                if (r2 == 0) goto L6c
                androidx.constraintlayout.widget.ConstraintLayout r2 = r3.f71088X
                int r4 = r2.getHeight()
                java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
                r5 = 2131363972(0x7f0a0884, float:1.8347768E38)
                r2.setTag(r5, r4)
                android.view.ViewGroup$LayoutParams r4 = r2.getLayoutParams()
                if (r4 == 0) goto L64
                android.view.View r3 = r3.f30564d
                android.content.Context r3 = r3.getContext()
                int r3 = com.apple.android.music.utils.f1.d(r3)
                r4.height = r3
                r2.setLayoutParams(r4)
                return
            L64:
                java.lang.NullPointerException r2 = new java.lang.NullPointerException
                java.lang.String r3 = "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams"
                r2.<init>(r3)
                throw r2
            L6c:
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$u, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3745u implements com.airbnb.epoxy.b0<p054c8.a, com.apple.android.music.common.recyclerview.AbsolutePeekCarousel> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.listennow.ListenNowEpoxyController f45042a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.Recommendation f45043b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f45044c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ N8.c.b f45045d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ p054c8.b f45046e;

        public C3745u(com.apple.android.music.listennow.ListenNowEpoxyController r1, com.apple.android.music.mediaapi.models.Recommendation r2, int r3, N8.c.b r4, p054c8.b r5) {
                r0 = this;
                r0.<init>()
                r0.f45042a = r1
                r0.f45043b = r2
                r0.f45044c = r3
                r0.f45045d = r4
                r0.f45046e = r5
                return
        }

        @Override // com.airbnb.epoxy.b0
        public final void onModelBound(com.airbnb.epoxy.AbstractC3245w r1, com.apple.android.music.common.recyclerview.AbsolutePeekCarousel r2, int r3) {
                r0 = this;
                c8.a r1 = (p054c8.a) r1
                com.apple.android.music.common.recyclerview.AbsolutePeekCarousel r2 = (com.apple.android.music.common.recyclerview.AbsolutePeekCarousel) r2
                if (r2 == 0) goto Le
                c8.b r1 = r0.f45046e
                r1.c(r2)
                r1.a(r2)
            Le:
                com.apple.android.music.listennow.ListenNowEpoxyController r1 = r0.f45042a
                com.apple.android.music.mediaapi.models.Recommendation r2 = r0.f45043b
                int r3 = r0.f45044c
                N8.c$b r0 = r0.f45045d
                com.apple.android.music.listennow.ListenNowEpoxyController.access$logRecommendationImpression(r1, r2, r3, r0)
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$v, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3746v implements com.airbnb.epoxy.g0<p054c8.a, com.apple.android.music.common.recyclerview.AbsolutePeekCarousel> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p054c8.b f45047a;

        public C3746v(p054c8.b r1) {
                r0 = this;
                r0.<init>()
                r0.f45047a = r1
                return
        }

        @Override // com.airbnb.epoxy.g0
        public final void d(com.airbnb.epoxy.AbstractC3245w r1, com.apple.android.music.common.recyclerview.AbsolutePeekCarousel r2) {
                r0 = this;
                c8.a r1 = (p054c8.a) r1
                com.apple.android.music.common.recyclerview.AbsolutePeekCarousel r2 = (com.apple.android.music.common.recyclerview.AbsolutePeekCarousel) r2
                if (r2 == 0) goto Lb
                c8.b r0 = r0.f45047a
                r0.c(r2)
            Lb:
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$w, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3747w implements com.airbnb.epoxy.i0<p054c8.a, com.apple.android.music.common.recyclerview.AbsolutePeekCarousel> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.listennow.ListenNowEpoxyController f45048a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.Recommendation f45049b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f45050c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ N8.c.b f45051d;

        public C3747w(com.apple.android.music.listennow.ListenNowEpoxyController r1, com.apple.android.music.mediaapi.models.Recommendation r2, int r3, N8.c.b r4) {
                r0 = this;
                r0.<init>()
                r0.f45048a = r1
                r0.f45049b = r2
                r0.f45050c = r3
                r0.f45051d = r4
                return
        }

        @Override // com.airbnb.epoxy.i0
        public final void g(com.airbnb.epoxy.AbstractC3245w r1, com.apple.android.music.common.recyclerview.AbsolutePeekCarousel r2, int r3) {
                r0 = this;
                c8.a r1 = (p054c8.a) r1
                com.apple.android.music.common.recyclerview.AbsolutePeekCarousel r2 = (com.apple.android.music.common.recyclerview.AbsolutePeekCarousel) r2
                if (r3 != 0) goto L11
                com.apple.android.music.listennow.ListenNowEpoxyController r1 = r0.f45048a
                com.apple.android.music.mediaapi.models.Recommendation r2 = r0.f45049b
                int r3 = r0.f45050c
                N8.c$b r0 = r0.f45051d
                com.apple.android.music.listennow.ListenNowEpoxyController.access$logRecommendationImpression(r1, r2, r3, r0)
            L11:
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$x, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3748x extends com.apple.android.music.M0 {

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        public final /* synthetic */ kotlin.jvm.internal.F<com.apple.android.music.figarometrics.events.ComponentRenderEvent> f45052f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.listennow.ListenNowEpoxyController f45053g0;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f45054h0;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f45055i0;

        public C3748x(kotlin.jvm.internal.F<com.apple.android.music.figarometrics.events.ComponentRenderEvent> r1, com.apple.android.music.listennow.ListenNowEpoxyController r2, java.lang.String r3, com.apple.android.music.mediaapi.models.MediaEntity r4) {
                r0 = this;
                r0.f45052f0 = r1
                r0.f45053g0 = r2
                r0.f45054h0 = r3
                r0.f45055i0 = r4
                r0.<init>()
                return
        }

        @Override // com.airbnb.epoxy.D
        public final /* bridge */ /* synthetic */ void E(com.airbnb.epoxy.AbstractC3243u r1) {
                r0 = this;
                com.airbnb.epoxy.l$a r1 = (com.airbnb.epoxy.AbstractC3235l.a) r1
                r0.N(r1)
                return
        }

        @Override // com.airbnb.epoxy.D
        public final /* bridge */ /* synthetic */ void F(com.airbnb.epoxy.AbstractC3243u r1) {
                r0 = this;
                com.airbnb.epoxy.l$a r1 = (com.airbnb.epoxy.AbstractC3235l.a) r1
                r0.O(r1)
                return
        }

        @Override // com.airbnb.epoxy.AbstractC3235l
        public final void J(com.airbnb.epoxy.AbstractC3235l.a r9, com.airbnb.epoxy.AbstractC3245w<?> r10) {
                r8 = this;
                java.lang.String r0 = "holder"
                kotlin.jvm.internal.l.g(r9, r0)
                super.J(r9, r10)
                androidx.databinding.ViewDataBinding r9 = r9.f37500a
                kotlin.jvm.internal.l.d(r9)
                boolean r0 = r10 instanceof com.apple.android.music.M0
                com.apple.android.music.listennow.ListenNowEpoxyController r1 = r8.f45053g0
                java.lang.String r2 = "upcomingTime(...)"
                java.lang.String r3 = "liveBadge"
                java.lang.String r4 = "upcomingText"
                if (r0 == 0) goto Lcf
                boolean r5 = r9 instanceof p338q8.AbstractC6233zb
                if (r5 == 0) goto Lcf
                r5 = r10
                com.apple.android.music.M0 r5 = (com.apple.android.music.M0) r5
                java.lang.String r6 = r5.f38097d0
                if (r6 == 0) goto L49
                int r6 = r6.length()
                if (r6 <= 0) goto L49
                boolean r6 = r8.f38096c0
                if (r6 == 0) goto L49
                r2 = r9
                q8.zb r2 = (p338q8.AbstractC6233zb) r2
                q8.D3 r6 = r2.f74066h0
                com.apple.android.music.common.views.CustomTextView r7 = r6.f69756X
                java.lang.String r5 = r5.f38097d0
                r7.setText(r5)
                android.view.View r2 = r2.f74062d0
                kotlin.jvm.internal.l.f(r2, r3)
                com.apple.android.music.common.views.CustomTextView r3 = r6.f69756X
                kotlin.jvm.internal.l.f(r3, r4)
                com.apple.android.music.listennow.ListenNowEpoxyController.access$animateLiveBadgingTransition(r1, r2, r3)
                goto Lfb
            L49:
                boolean r6 = r5.f38096c0
                if (r6 == 0) goto L6b
                java.lang.String r6 = r8.f38097d0
                if (r6 == 0) goto L6b
                int r6 = r6.length()
                if (r6 <= 0) goto L6b
                r2 = r9
                q8.zb r2 = (p338q8.AbstractC6233zb) r2
                q8.D3 r5 = r2.f74066h0
                com.apple.android.music.common.views.CustomTextView r5 = r5.f69756X
                kotlin.jvm.internal.l.f(r5, r4)
                android.view.View r2 = r2.f74062d0
                kotlin.jvm.internal.l.f(r2, r3)
                com.apple.android.music.listennow.ListenNowEpoxyController.access$animateLiveBadgingTransition(r1, r5, r2)
                goto Lfb
            L6b:
                boolean r6 = r5.f38096c0
                if (r6 == 0) goto L80
                boolean r6 = r8.f38096c0
                if (r6 != 0) goto L80
                r2 = r9
                q8.zb r2 = (p338q8.AbstractC6233zb) r2
                android.view.View r2 = r2.f74062d0
                kotlin.jvm.internal.l.f(r2, r3)
                com.apple.android.music.listennow.ListenNowEpoxyController.access$animateLiveBadgingExpiration(r1, r2)
                goto Lfb
            L80:
                java.lang.String r3 = r5.f38097d0
                if (r3 == 0) goto La9
                int r3 = r3.length()
                if (r3 <= 0) goto La9
                java.lang.String r3 = r8.f38097d0
                if (r3 == 0) goto L94
                int r3 = r3.length()
                if (r3 != 0) goto La9
            L94:
                r2 = r9
                q8.zb r2 = (p338q8.AbstractC6233zb) r2
                q8.D3 r2 = r2.f74066h0
                com.apple.android.music.common.views.CustomTextView r3 = r2.f69756X
                java.lang.String r5 = r5.f38097d0
                r3.setText(r5)
                com.apple.android.music.common.views.CustomTextView r2 = r2.f69756X
                kotlin.jvm.internal.l.f(r2, r4)
                com.apple.android.music.listennow.ListenNowEpoxyController.access$animateLiveBadgingExpiration(r1, r2)
                goto Lfb
            La9:
                java.lang.String r3 = r5.f38097d0
                if (r3 == 0) goto Lfb
                java.lang.String r6 = r8.f38097d0
                if (r6 == 0) goto Lfb
                boolean r3 = r3.equals(r6)
                if (r3 != 0) goto Lfb
                r3 = r9
                q8.zb r3 = (p338q8.AbstractC6233zb) r3
                q8.D3 r3 = r3.f74066h0
                com.apple.android.music.common.views.CustomTextView r3 = r3.f69756X
                kotlin.jvm.internal.l.f(r3, r4)
                java.lang.String r4 = r5.f38097d0
                kotlin.jvm.internal.l.f(r4, r2)
                java.lang.String r5 = r8.f38097d0
                kotlin.jvm.internal.l.f(r5, r2)
                com.apple.android.music.listennow.ListenNowEpoxyController.access$animateLiveBadgingUpdate(r1, r3, r4, r5)
                goto Lfb
            Lcf:
                com.apple.android.music.listennow.ListenNowEpoxyController.access$getTAG$cp()
                kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
                java.lang.Class<com.apple.android.music.listennow.ListenNowEpoxyController$x> r3 = com.apple.android.music.listennow.ListenNowEpoxyController.C3748x.class
                vi.d r3 = r2.b(r3)
                r3.i()
                java.lang.Class r3 = r10.getClass()
                vi.d r3 = r2.b(r3)
                r3.i()
                java.lang.Class r3 = r9.getClass()
                vi.d r2 = r2.b(r3)
                r2.i()
                java.lang.Throwable r2 = new java.lang.Throwable
                r2.<init>()
                r2.fillInStackTrace()
            Lfb:
                if (r0 == 0) goto L135
                boolean r0 = r9 instanceof p338q8.AbstractC6233zb
                if (r0 == 0) goto L135
                com.apple.android.music.mediaapi.models.MediaEntity r0 = r8.f45055i0
                java.lang.String r2 = r8.f45054h0
                if (r2 != 0) goto L10b
                java.lang.String r2 = r0.getExplanation()
            L10b:
                r4 = r2
                java.lang.String r2 = r8.f38089V
                com.apple.android.music.M0 r10 = (com.apple.android.music.M0) r10
                java.lang.String r10 = r10.f38089V
                q8.zb r9 = (p338q8.AbstractC6233zb) r9
                java.lang.String r3 = "videoTexture"
                android.view.TextureView r9 = r9.f74067i0
                kotlin.jvm.internal.l.f(r9, r3)
                boolean r10 = com.apple.android.music.listennow.ListenNowEpoxyController.access$cardNeedsVideoPreparation(r1, r2, r10, r9, r4)
                if (r10 == 0) goto L135
                com.apple.android.music.listennow.ListenNowEpoxyController.access$getTAG$cp()
                java.lang.String r2 = r8.f38089V
                java.lang.String r5 = r0.getId()
                java.lang.String r6 = "PosterItem"
                r3 = r9
                com.apple.android.music.figarometrics.events.ComponentRenderEvent r9 = com.apple.android.music.listennow.ListenNowEpoxyController.access$prepareVideoForCard(r1, r2, r3, r4, r5, r6)
                kotlin.jvm.internal.F<com.apple.android.music.figarometrics.events.ComponentRenderEvent> r8 = r8.f45052f0
                r8.f62969a = r9
            L135:
                return
        }

        public final void N(com.airbnb.epoxy.AbstractC3235l.a r7) {
                r6 = this;
                java.lang.String r0 = "vh"
                kotlin.jvm.internal.l.g(r7, r0)
                androidx.databinding.ViewDataBinding r7 = r7.f37500a
                boolean r0 = r7 instanceof p338q8.AbstractC6233zb
                if (r0 == 0) goto Le
                q8.zb r7 = (p338q8.AbstractC6233zb) r7
                goto Lf
            Le:
                r7 = 0
            Lf:
                if (r7 == 0) goto L35
                java.lang.String r1 = r7.f74074p0
                java.lang.String r0 = "videoTexture"
                android.view.TextureView r2 = r7.f74067i0
                kotlin.jvm.internal.l.f(r2, r0)
                java.lang.String r7 = r6.f45054h0
                com.apple.android.music.mediaapi.models.MediaEntity r0 = r6.f45055i0
                if (r7 != 0) goto L24
                java.lang.String r7 = r0.getExplanation()
            L24:
                r3 = r7
                java.lang.String r4 = r0.getId()
                java.lang.String r5 = "PosterItem"
                com.apple.android.music.listennow.ListenNowEpoxyController r0 = r6.f45053g0
                com.apple.android.music.figarometrics.events.ComponentRenderEvent r7 = com.apple.android.music.listennow.ListenNowEpoxyController.access$prepareVideoForCard(r0, r1, r2, r3, r4, r5)
                kotlin.jvm.internal.F<com.apple.android.music.figarometrics.events.ComponentRenderEvent> r6 = r6.f45052f0
                r6.f62969a = r7
            L35:
                return
        }

        public final void O(com.airbnb.epoxy.AbstractC3235l.a r2) {
                r1 = this;
                java.lang.String r0 = "vh"
                kotlin.jvm.internal.l.g(r2, r0)
                androidx.databinding.ViewDataBinding r2 = r2.f37500a
                boolean r0 = r2 instanceof p338q8.AbstractC6233zb
                if (r0 == 0) goto Le
                q8.zb r2 = (p338q8.AbstractC6233zb) r2
                goto Lf
            Le:
                r2 = 0
            Lf:
                if (r2 == 0) goto L23
                java.lang.String r0 = "videoTexture"
                android.view.TextureView r2 = r2.f74067i0
                kotlin.jvm.internal.l.f(r2, r0)
                kotlin.jvm.internal.F<com.apple.android.music.figarometrics.events.ComponentRenderEvent> r0 = r1.f45052f0
                T r0 = r0.f62969a
                com.apple.android.music.figarometrics.events.ComponentRenderEvent r0 = (com.apple.android.music.figarometrics.events.ComponentRenderEvent) r0
                com.apple.android.music.listennow.ListenNowEpoxyController r1 = r1.f45053g0
                com.apple.android.music.listennow.ListenNowEpoxyController.access$cleanupVideoForCard(r1, r2, r0)
            L23:
                return
        }

        @Override // com.airbnb.epoxy.AbstractC3235l, com.airbnb.epoxy.AbstractC3245w
        public final /* bridge */ /* synthetic */ void f(com.airbnb.epoxy.AbstractC3243u r1, com.airbnb.epoxy.AbstractC3245w r2) {
                r0 = this;
                com.airbnb.epoxy.l$a r1 = (com.airbnb.epoxy.AbstractC3235l.a) r1
                r0.J(r1, r2)
                return
        }

        @Override // com.airbnb.epoxy.AbstractC3235l, com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
        public final /* bridge */ /* synthetic */ void h(com.airbnb.epoxy.AbstractC3245w r1, java.lang.Object r2) {
                r0 = this;
                com.airbnb.epoxy.l$a r2 = (com.airbnb.epoxy.AbstractC3235l.a) r2
                r0.J(r2, r1)
                return
        }

        @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
        public final /* bridge */ /* synthetic */ void u(java.lang.Object r1) {
                r0 = this;
                com.airbnb.epoxy.l$a r1 = (com.airbnb.epoxy.AbstractC3235l.a) r1
                r0.N(r1)
                return
        }

        @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
        public final /* bridge */ /* synthetic */ void v(java.lang.Object r1) {
                r0 = this;
                com.airbnb.epoxy.l$a r1 = (com.airbnb.epoxy.AbstractC3235l.a) r1
                r0.O(r1)
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$y, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3749y implements com.airbnb.epoxy.b0<com.apple.android.music.M0, com.airbnb.epoxy.AbstractC3235l.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.lang.Integer f45056a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public java.lang.Integer f45057b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f45058c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.listennow.ListenNowEpoxyController f45059d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.Recommendation f45060e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f45061f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.internals.EditorialVideo f45062g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ androidx.lifecycle.MutableLiveData<java.lang.String[]> f45063h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ boolean f45064j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.S0 f45065k;
        public final /* synthetic */ androidx.lifecycle.K<java.lang.String[]> l;

        public C3749y(com.apple.android.music.mediaapi.models.MediaEntity r1, com.apple.android.music.listennow.ListenNowEpoxyController r2, com.apple.android.music.mediaapi.models.Recommendation r3, java.lang.String r4, com.apple.android.music.mediaapi.models.internals.EditorialVideo r5, androidx.lifecycle.MutableLiveData<java.lang.String[]> r6, boolean r7, com.apple.android.music.common.S0 r8, androidx.lifecycle.K<java.lang.String[]> r9) {
                r0 = this;
                r0.<init>()
                r0.f45058c = r1
                r0.f45059d = r2
                r0.f45060e = r3
                r0.f45061f = r4
                r0.f45062g = r5
                r0.f45063h = r6
                r0.f45064j = r7
                r0.f45065k = r8
                r0.l = r9
                return
        }

        public final void a(p338q8.AbstractC6233zb r6) {
                r5 = this;
                java.lang.Integer r0 = r5.f45056a
                r1 = 2
                r2 = 1
                if (r0 == 0) goto L1e
                java.lang.String r3 = r6.f74075q0
                boolean r3 = android.text.TextUtils.isEmpty(r3)
                if (r3 == 0) goto L10
                r3 = 3
                goto L19
            L10:
                int r3 = r0.intValue()
                if (r3 != r2) goto L18
                r3 = r1
                goto L19
            L18:
                r3 = r2
            L19:
                com.apple.android.music.common.views.CustomTextView r4 = r6.f74064f0
                r4.setMaxLines(r3)
            L1e:
                java.lang.Integer r3 = r5.f45057b
                if (r0 == 0) goto L40
                if (r3 == 0) goto L40
                int r0 = r0.intValue()
                int r3 = r3.intValue()
                int r3 = r3 + r0
                com.apple.android.music.common.views.CustomTextView r6 = r6.f74058Z
                if (r3 == r2) goto L3d
                if (r3 == r1) goto L39
                r0 = 8
                r6.setVisibility(r0)
                goto L40
            L39:
                r6.setMaxLines(r2)
                goto L40
            L3d:
                r6.setMaxLines(r1)
            L40:
                r6 = 0
                r5.f45056a = r6
                r5.f45057b = r6
                return
        }

        @Override // com.airbnb.epoxy.b0
        public final void onModelBound(com.airbnb.epoxy.AbstractC3245w r12, com.airbnb.epoxy.AbstractC3235l.a r13, int r14) {
                r11 = this;
                r1 = r12
                com.apple.android.music.M0 r1 = (com.apple.android.music.M0) r1
                com.airbnb.epoxy.l$a r13 = (com.airbnb.epoxy.AbstractC3235l.a) r13
                r12 = 0
                if (r13 == 0) goto Lb
                androidx.databinding.ViewDataBinding r13 = r13.f37500a
                goto Lc
            Lb:
                r13 = r12
            Lc:
                boolean r0 = r13 instanceof p338q8.AbstractC6233zb
                if (r0 == 0) goto L13
                q8.zb r13 = (p338q8.AbstractC6233zb) r13
                goto L14
            L13:
                r13 = r12
            L14:
                if (r13 == 0) goto Le5
                J4.v r0 = new J4.v
                r2 = 2
                r0.<init>(r11, r2, r13)
                com.apple.android.music.common.views.CustomTextView r2 = r13.f74065g0
                r2.post(r0)
                J4.w r0 = new J4.w
                r2 = 5
                r0.<init>(r11, r2, r13)
                com.apple.android.music.common.views.CustomTextView r2 = r13.f74064f0
                r2.post(r0)
                com.apple.android.music.mediaapi.models.MediaEntity r3 = r11.f45058c
                boolean r0 = r3 instanceof com.apple.android.music.mediaapi.models.Playlist
                com.apple.android.music.listennow.ListenNowEpoxyController r10 = r11.f45059d
                if (r0 == 0) goto L3c
                r0 = r3
                com.apple.android.music.mediaapi.models.Playlist r0 = (com.apple.android.music.mediaapi.models.Playlist) r0
                java.lang.String r0 = com.apple.android.music.listennow.ListenNowEpoxyController.access$getChinAccessibilitySubtitle(r10, r0)
                goto L40
            L3c:
                java.lang.String r0 = r3.getSubtitle()
            L40:
                r2.setContentDescription(r0)
                android.os.Bundle r5 = new android.os.Bundle
                r5.<init>()
                java.lang.String r0 = "KEY_IS_LIVE_NOW"
                boolean r2 = r11.f45064j
                r5.putBoolean(r0, r2)
                com.apple.android.music.listennow.s r0 = new com.apple.android.music.listennow.s
                com.apple.android.music.common.S0 r2 = r11.f45065k
                r4 = r14
                r0.<init>(r1, r2, r3, r4, r5)
                androidx.constraintlayout.widget.ConstraintLayout r14 = r13.f74057Y
                r14.setOnClickListener(r0)
                com.apple.android.music.listennow.t r0 = new com.apple.android.music.listennow.t
                r0.<init>(r2, r3, r4)
                r14.setOnLongClickListener(r0)
                com.apple.android.music.mediaapi.models.Recommendation r14 = r11.f45060e
                java.lang.String r7 = r14.getId()
                java.lang.String r6 = "PosterItem"
                r9 = 96
                r5 = r4
                android.view.View r4 = r13.f30564d
                r8 = 0
                N8.c$b r0 = com.apple.android.music.metrics.c.c(r3, r4, r5, r6, r7, r8, r9)
                r4 = r5
                java.lang.String r1 = r3.getExplanation()
                r0.f13242j = r1
                java.lang.String r1 = r11.f45061f
                r0.f13243k = r1
                com.apple.android.music.mediaapi.models.internals.EditorialVideo r1 = r11.f45062g
                if (r1 == 0) goto L8a
                java.lang.String r1 = r1.getHlsVideoUrl()
                goto L8b
            L8a:
                r1 = r12
            L8b:
                r2 = 0
                if (r1 == 0) goto L90
                r1 = 1
                goto L91
            L90:
                r1 = r2
            L91:
                r0.l = r1
                N8.d r1 = r10.getImpressionLogger()
                if (r1 == 0) goto La4
                N8.c r0 = r0.a()
                java.lang.String r14 = r14.getId()
                r1.k(r0, r14)
            La4:
                java.lang.Integer r14 = java.lang.Integer.valueOf(r4)
                android.view.View r0 = r13.f30564d
                r1 = 2131363718(0x7f0a0786, float:1.8347253E38)
                r0.setTag(r1, r14)
                java.lang.Long r14 = r3.getPersistentId()
                if (r14 == 0) goto Le5
                androidx.lifecycle.MutableLiveData<java.lang.String[]> r6 = r11.f45063h
                java.lang.Object r14 = r6.getValue()
                if (r14 != 0) goto Le5
                androidx.lifecycle.C r14 = com.apple.android.music.listennow.ListenNowEpoxyController.access$getMViewLifecycleOwner$p(r10)
                r13.g0(r14)
                androidx.lifecycle.C r13 = com.apple.android.music.listennow.ListenNowEpoxyController.access$getMViewLifecycleOwner$p(r10)
                if (r13 == 0) goto Ld2
                androidx.lifecycle.K<java.lang.String[]> r11 = r11.l
                if (r11 == 0) goto Ld2
                r6.observe(r13, r11)
            Ld2:
                com.apple.android.music.model.CollectionItemView r5 = r3.toCollectionItemView(r12, r2)
                if (r5 == 0) goto Le5
                com.apple.android.music.model.extensions.DelegatingCollectionItemView r4 = new com.apple.android.music.model.extensions.DelegatingCollectionItemView
                r7 = 0
                r8 = 4
                r9 = 0
                r4.<init>(r5, r6, r7, r8, r9)
                com.apple.android.music.common.N r11 = com.apple.android.music.common.N.INSTANCE
                r11.w(r4)
            Le5:
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowEpoxyController$z, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3750z implements com.airbnb.epoxy.h0<com.apple.android.music.M0, com.airbnb.epoxy.AbstractC3235l.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f45066a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.Recommendation f45067b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f45068c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.listennow.ListenNowEpoxyController f45069d;

        public C3750z(com.apple.android.music.mediaapi.models.MediaEntity r1, com.apple.android.music.mediaapi.models.Recommendation r2, java.lang.String r3, com.apple.android.music.listennow.ListenNowEpoxyController r4) {
                r0 = this;
                r0.<init>()
                r0.f45066a = r1
                r0.f45067b = r2
                r0.f45068c = r3
                r0.f45069d = r4
                return
        }

        @Override // com.airbnb.epoxy.h0
        public final void a(com.airbnb.epoxy.AbstractC3235l r12, com.airbnb.epoxy.AbstractC3235l.a r13, float r14, float r15, int r16, int r17) {
                r11 = this;
                r2 = r12
                com.apple.android.music.M0 r2 = (com.apple.android.music.M0) r2
                r2 = 0
                if (r13 == 0) goto L9
                androidx.databinding.ViewDataBinding r1 = r13.f37500a
                goto La
            L9:
                r1 = r2
            La:
                boolean r3 = r1 instanceof p338q8.AbstractC6233zb
                if (r3 == 0) goto L11
                r2 = r1
                q8.zb r2 = (p338q8.AbstractC6233zb) r2
            L11:
                if (r2 == 0) goto Lda
                android.view.TextureView r1 = r2.f74067i0
                android.view.TextureView$SurfaceTextureListener r1 = r1.getSurfaceTextureListener()
                java.lang.String r3 = r2.f74074p0
                if (r3 == 0) goto Lda
                boolean r3 = r1 instanceof Y7.d
                if (r3 == 0) goto Lda
                r3 = 1120403456(0x42c80000, float:100.0)
                int r3 = (r15 > r3 ? 1 : (r15 == r3 ? 0 : -1))
                if (r3 != 0) goto L28
                goto L2d
            L28:
                r3 = 0
                int r3 = (r15 > r3 ? 1 : (r15 == r3 ? 0 : -1))
                if (r3 != 0) goto L36
            L2d:
                com.apple.android.music.listennow.ListenNowEpoxyController.access$getTAG$cp()
                r3 = r1
                Y7.d r3 = (Y7.d) r3
                r3.c()
            L36:
                r3 = 1114636288(0x42700000, float:60.0)
                int r4 = (r15 > r3 ? 1 : (r15 == r3 ? 0 : -1))
                com.apple.android.music.mediaapi.models.MediaEntity r5 = r11.f45066a
                com.apple.android.music.mediaapi.models.Recommendation r6 = r11.f45067b
                com.apple.android.music.listennow.ListenNowEpoxyController r7 = r11.f45069d
                r8 = 1120272384(0x42c60000, float:99.0)
                r9 = 1
                java.lang.String r0 = r11.f45068c
                if (r4 < 0) goto L8f
                int r4 = (r14 > r8 ? 1 : (r14 == r8 ? 0 : -1))
                if (r4 < 0) goto L8f
                r4 = r1
                Y7.d r4 = (Y7.d) r4
                boolean r10 = r4.c()
                if (r10 != 0) goto L8f
                r4.b()
                java.lang.String r1 = r6.getId()
                java.lang.String r3 = "PosterItem"
                r4 = 96
                android.view.View r2 = r2.f30564d
                r8 = -1
                r10 = 0
                r15 = r1
                r12 = r2
                r14 = r3
                r17 = r4
                r11 = r5
                r13 = r8
                r16 = r10
                N8.c$b r1 = com.apple.android.music.metrics.c.c(r11, r12, r13, r14, r15, r16, r17)
                r4 = r11
                java.lang.String r2 = r4.getExplanation()
                r1.f13242j = r2
                r1.f13243k = r0
                r1.l = r9
                r1.f13244m = r9
                N8.d r0 = r7.getImpressionLogger()
                if (r0 == 0) goto Lda
                N8.c r1 = r1.a()
                java.lang.String r2 = r6.getId()
                r0.k(r1, r2)
                return
            L8f:
                r4 = r5
                int r3 = (r15 > r3 ? 1 : (r15 == r3 ? 0 : -1))
                if (r3 < 0) goto L98
                int r3 = (r14 > r8 ? 1 : (r14 == r8 ? 0 : -1))
                if (r3 >= 0) goto Lda
            L98:
                Y7.d r1 = (Y7.d) r1
                boolean r3 = r1.c()
                if (r3 == 0) goto Lda
                r1.a()
                java.lang.String r1 = r6.getId()
                java.lang.String r3 = "PosterItem"
                r5 = 96
                android.view.View r2 = r2.f30564d
                r8 = -1
                r10 = 0
                r15 = r1
                r12 = r2
                r14 = r3
                r11 = r4
                r17 = r5
                r13 = r8
                r16 = r10
                N8.c$b r1 = com.apple.android.music.metrics.c.c(r11, r12, r13, r14, r15, r16, r17)
                java.lang.String r2 = r4.getExplanation()
                r1.f13242j = r2
                r1.f13243k = r0
                r1.l = r9
                r0 = 0
                r1.f13244m = r0
                N8.d r0 = r7.getImpressionLogger()
                if (r0 == 0) goto Lda
                N8.c r1 = r1.a()
                java.lang.String r2 = r6.getId()
                r0.k(r1, r2)
            Lda:
                return
        }
    }

    static {
            com.apple.android.music.listennow.ListenNowEpoxyController$b r0 = new com.apple.android.music.listennow.ListenNowEpoxyController$b
            r0.<init>()
            com.apple.android.music.listennow.ListenNowEpoxyController.Companion = r0
            return
    }

    public ListenNowEpoxyController(android.content.Context r3, com.apple.android.music.listennow.ListenNowViewModel r4, p308oi.a<kotlin.Unit> r5, Xa.b r6, androidx.lifecycle.C r7) {
            r2 = this;
            java.lang.String r0 = "mCtx"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "mViewModel"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "onShowLocationPicker"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "mSocialBadging"
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.String r0 = "viewLifecycleOwner"
            kotlin.jvm.internal.l.g(r7, r0)
            r0 = 0
            r1 = 3
            r2.<init>(r0, r0, r1, r0)
            r2.mCtx = r3
            r2.mViewModel = r4
            r2.onShowLocationPicker = r5
            r2.mSocialBadging = r6
            android.content.res.Resources r4 = r3.getResources()
            r5 = 2131427367(0x7f0b0027, float:1.8476348E38)
            int r4 = r4.getInteger(r5)
            r2.POWER_SWOOSH_ITEMS_ON_SCREEN = r4
            android.content.res.Resources r4 = r3.getResources()
            r5 = 2131427368(0x7f0b0028, float:1.847635E38)
            int r4 = r4.getInteger(r5)
            r2.STANDARD_SWOOSH_ITEMS_ON_SCREEN = r4
            android.content.res.Resources r4 = r3.getResources()
            r5 = 2131165498(0x7f07013a, float:1.7945215E38)
            int r4 = r4.getDimensionPixelSize(r5)
            r2.endSpacing = r4
            android.content.res.Resources r4 = r3.getResources()
            r5 = 2131165485(0x7f07012d, float:1.7945188E38)
            int r4 = r4.getDimensionPixelSize(r5)
            r2.itemSpacing = r4
            android.content.res.Resources r3 = r3.getResources()
            r4 = 2131165486(0x7f07012e, float:1.794519E38)
            int r3 = r3.getDimensionPixelSize(r4)
            r2.peek = r3
            r2.mViewLifecycleOwner = r7
            q8.W2 r3 = new q8.W2
            r3.<init>()
            r2.mBindingComp = r3
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            r3.<init>()
            r2.duplicateIds = r3
            java.util.LinkedHashSet r3 = new java.util.LinkedHashSet
            r3.<init>()
            r2.mInflectionPtsLookupIds = r3
            b9.d r3 = new b9.d
            r4 = 1
            r3.<init>(r7, r4, r2)
            ai.t r3 = p020ai.l.b(r3)
            r2.debouncedLookupInflectionPoints$delegate = r3
            N0.g r3 = new N0.g
            r4 = 2
            r3.<init>(r7, r4, r2)
            ai.t r3 = p020ai.l.b(r3)
            r2.countDownToLiveEvent$delegate = r3
            java.util.TreeSet r3 = new java.util.TreeSet
            com.apple.android.music.listennow.ListenNowEpoxyController$g0 r4 = new com.apple.android.music.listennow.ListenNowEpoxyController$g0
            r4.<init>()
            r3.<init>(r4)
            r2.mUpcomingLiveEvents = r3
            androidx.work.impl.utils.n r3 = new androidx.work.impl.utils.n
            r4 = 2
            r3.<init>(r7, r4, r2)
            ai.t r3 = p020ai.l.b(r3)
            r2.mUpcomingEventsLiveData$delegate = r3
            K.C0 r3 = new K.C0
            r4 = 2
            r3.<init>(r4)
            ai.t r3 = p020ai.l.b(r3)
            r2.mRecommendationsToRefresh$delegate = r3
            Sa.F r3 = new Sa.F
            r4 = 2
            r3.<init>(r4)
            ai.t r3 = p020ai.l.b(r3)
            r2.mCompDisposable$delegate = r3
            Sa.G r3 = new Sa.G
            r4 = 5
            r3.<init>(r4)
            ai.t r3 = p020ai.l.b(r3)
            r2.mImpressionRecyclerViews$delegate = r3
            F7.i r3 = new F7.i
            r4 = 3
            r3.<init>(r4)
            ai.t r3 = p020ai.l.b(r3)
            r2.mSocialHelper$delegate = r3
            I.I0 r3 = new I.I0
            r4 = 2
            r3.<init>(r4)
            ai.t r3 = p020ai.l.b(r3)
            r2.mRemovedRecommendedFriendIds$delegate = r3
            com.apple.android.music.listennow.ListenNowEpoxyController$f0 r3 = new com.apple.android.music.listennow.ListenNowEpoxyController$f0
            r3.<init>(r2)
            r2.mRecyclerViewAttachStateChangeListener = r3
            Y7.b r3 = new Y7.b
            r3.<init>()
            r2.mMotionMgrRegistry = r3
            c8.c r3 = new c8.c
            r3.<init>()
            r2.mEpoxyVisRegistry = r3
            c8.b r4 = new c8.b
            r4.<init>(r3)
            r2.mParentVisibilityTracker = r4
            androidx.lifecycle.u r3 = r7.getLifecycle()
            com.apple.android.music.listennow.ListenNowEpoxyController$a r4 = new com.apple.android.music.listennow.ListenNowEpoxyController$a
            r4.<init>(r7, r2)
            r3.a(r4)
            return
    }

    public static /* synthetic */ java.util.Set a() {
            java.util.Set r0 = mImpressionRecyclerViews_delegate$lambda$9()
            return r0
    }

    public static final /* synthetic */ void access$animateLiveBadgingExpiration(com.apple.android.music.listennow.ListenNowEpoxyController r0, android.view.View r1) {
            r0.animateLiveBadgingExpiration(r1)
            return
    }

    public static final /* synthetic */ void access$animateLiveBadgingTransition(com.apple.android.music.listennow.ListenNowEpoxyController r0, android.view.View r1, android.view.View r2) {
            r0.animateLiveBadgingTransition(r1, r2)
            return
    }

    public static final /* synthetic */ void access$animateLiveBadgingUpdate(com.apple.android.music.listennow.ListenNowEpoxyController r0, android.widget.TextView r1, java.lang.String r2, java.lang.String r3) {
            r0.animateLiveBadgingUpdate(r1, r2, r3)
            return
    }

    public static final /* synthetic */ boolean access$cardNeedsVideoPreparation(com.apple.android.music.listennow.ListenNowEpoxyController r0, java.lang.String r1, java.lang.String r2, android.view.TextureView r3, java.lang.String r4) {
            boolean r0 = r0.cardNeedsVideoPreparation(r1, r2, r3, r4)
            return r0
    }

    public static final /* synthetic */ void access$cleanupVideoForCard(com.apple.android.music.listennow.ListenNowEpoxyController r0, android.view.TextureView r1, com.apple.android.music.figarometrics.events.ComponentRenderEvent r2) {
            r0.cleanupVideoForCard(r1, r2)
            return
    }

    public static final /* synthetic */ java.lang.String access$getChinAccessibilitySubtitle(com.apple.android.music.listennow.ListenNowEpoxyController r0, com.apple.android.music.mediaapi.models.Playlist r1) {
            java.lang.String r0 = r0.getChinAccessibilitySubtitle(r1)
            return r0
    }

    public static final /* synthetic */ p308oi.l access$getDebouncedLookupInflectionPoints(com.apple.android.music.listennow.ListenNowEpoxyController r0) {
            oi.l r0 = r0.getDebouncedLookupInflectionPoints()
            return r0
    }

    public static final /* synthetic */ java.util.Map access$getDuplicateIds$p(com.apple.android.music.listennow.ListenNowEpoxyController r0) {
            java.util.Map<java.lang.String, java.lang.Integer> r0 = r0.duplicateIds
            return r0
    }

    public static final /* synthetic */ android.content.Context access$getMCtx$p(com.apple.android.music.listennow.ListenNowEpoxyController r0) {
            android.content.Context r0 = r0.mCtx
            return r0
    }

    public static final /* synthetic */ p054c8.c access$getMEpoxyVisRegistry$p(com.apple.android.music.listennow.ListenNowEpoxyController r0) {
            c8.c r0 = r0.mEpoxyVisRegistry
            return r0
    }

    public static final /* synthetic */ java.util.Set access$getMImpressionRecyclerViews(com.apple.android.music.listennow.ListenNowEpoxyController r0) {
            java.util.Set r0 = r0.getMImpressionRecyclerViews()
            return r0
    }

    public static final /* synthetic */ java.util.Set access$getMInflectionPtsLookupIds$p(com.apple.android.music.listennow.ListenNowEpoxyController r0) {
            java.util.Set<java.lang.String> r0 = r0.mInflectionPtsLookupIds
            return r0
    }

    public static final /* synthetic */ java.util.Set access$getMRecommendationsToRefresh(com.apple.android.music.listennow.ListenNowEpoxyController r0) {
            java.util.Set r0 = r0.getMRecommendationsToRefresh()
            return r0
    }

    public static final /* synthetic */ java.util.Set access$getMRemovedRecommendedFriendIds(com.apple.android.music.listennow.ListenNowEpoxyController r0) {
            java.util.Set r0 = r0.getMRemovedRecommendedFriendIds()
            return r0
    }

    public static final /* synthetic */ Xa.b access$getMSocialBadging$p(com.apple.android.music.listennow.ListenNowEpoxyController r0) {
            Xa.b r0 = r0.mSocialBadging
            return r0
    }

    public static final /* synthetic */ Xa.c access$getMSocialHelper(com.apple.android.music.listennow.ListenNowEpoxyController r0) {
            Xa.c r0 = r0.getMSocialHelper()
            return r0
    }

    public static final /* synthetic */ androidx.lifecycle.MutableLiveData access$getMUpcomingEventsLiveData(com.apple.android.music.listennow.ListenNowEpoxyController r0) {
            androidx.lifecycle.MutableLiveData r0 = r0.getMUpcomingEventsLiveData()
            return r0
    }

    public static final /* synthetic */ java.util.TreeSet access$getMUpcomingLiveEvents$p(com.apple.android.music.listennow.ListenNowEpoxyController r0) {
            java.util.TreeSet<ai.u<java.lang.String, com.apple.android.music.listennow.ListenNowEpoxyController$d, java.util.Date>> r0 = r0.mUpcomingLiveEvents
            return r0
    }

    public static final /* synthetic */ androidx.lifecycle.C access$getMViewLifecycleOwner$p(com.apple.android.music.listennow.ListenNowEpoxyController r0) {
            androidx.lifecycle.C r0 = r0.mViewLifecycleOwner
            return r0
    }

    public static final /* synthetic */ com.apple.android.music.listennow.ListenNowViewModel access$getMViewModel$p(com.apple.android.music.listennow.ListenNowEpoxyController r0) {
            com.apple.android.music.listennow.ListenNowViewModel r0 = r0.mViewModel
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getMetricsKind(com.apple.android.music.listennow.ListenNowEpoxyController r0, com.apple.android.music.mediaapi.models.MediaEntity r1) {
            java.lang.String r0 = r0.getMetricsKind(r1)
            return r0
    }

    public static final /* synthetic */ p308oi.a access$getOnShowLocationPicker$p(com.apple.android.music.listennow.ListenNowEpoxyController r0) {
            oi.a<kotlin.Unit> r0 = r0.onShowLocationPicker
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.listennow.ListenNowEpoxyController.TAG
            return r0
    }

    public static final /* synthetic */ void access$handleTooltipDismiss(com.apple.android.music.listennow.ListenNowEpoxyController r0) {
            r0.handleTooltipDismiss()
            return
    }

    public static final /* synthetic */ void access$logRecommendationImpression(com.apple.android.music.listennow.ListenNowEpoxyController r0, com.apple.android.music.mediaapi.models.Recommendation r1, int r2, N8.c.b r3) {
            r0.logRecommendationImpression(r1, r2, r3)
            return
    }

    public static final /* synthetic */ void access$lookupInflectionPoints(com.apple.android.music.listennow.ListenNowEpoxyController r0, java.util.Set r1) {
            r0.lookupInflectionPoints(r1)
            return
    }

    public static final /* synthetic */ com.apple.android.music.figarometrics.events.ComponentRenderEvent access$prepareVideoForCard(com.apple.android.music.listennow.ListenNowEpoxyController r0, java.lang.String r1, android.view.TextureView r2, java.lang.String r3, java.lang.String r4, java.lang.String r5) {
            com.apple.android.music.figarometrics.events.ComponentRenderEvent r0 = r0.prepareVideoForCard(r1, r2, r3, r4, r5)
            return r0
    }

    public static final /* synthetic */ void access$refreshInflectionPoints(com.apple.android.music.listennow.ListenNowEpoxyController r0) {
            r0.refreshInflectionPoints()
            return
    }

    public static final /* synthetic */ void access$setMViewLifecycleOwner$p(com.apple.android.music.listennow.ListenNowEpoxyController r0, androidx.lifecycle.C r1) {
            r0.mViewLifecycleOwner = r1
            return
    }

    private final N8.c.b addSectionHeader(com.apple.android.music.mediaapi.models.Recommendation r17, com.apple.android.music.common.S0 r18, java.lang.String r19, boolean r20) {
            r16 = this;
            r0 = r16
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r17.getAttributes()
            r9 = 0
            if (r1 == 0) goto Le
            java.lang.String r1 = r1.getKind()
            goto Lf
        Le:
            r1 = r9
        Lf:
            java.lang.String r2 = "concerts-for-you"
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 != 0) goto L2b
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r17.getAttributes()
            if (r1 == 0) goto L22
            java.lang.String r1 = r1.getKind()
            goto L23
        L22:
            r1 = r9
        L23:
            java.lang.String r2 = "MusicConcertsEmptyShelf"
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 == 0) goto L32
        L2b:
            r3 = r17
            r5 = r18
            r6 = r19
            goto L67
        L32:
            java.util.Map r1 = r17.getRelationships()
            if (r1 == 0) goto L50
            java.lang.String r2 = "primary-content"
            java.lang.Object r1 = r1.get(r2)
            com.apple.android.music.mediaapi.models.internals.Relationship r1 = (com.apple.android.music.mediaapi.models.internals.Relationship) r1
            if (r1 == 0) goto L50
            com.apple.android.music.mediaapi.models.MediaEntity[] r1 = r1.getEntities()
            if (r1 == 0) goto L50
            java.lang.Object r1 = p042bi.n.S(r1)
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            r4 = r1
            goto L51
        L50:
            r4 = r9
        L51:
            ai.t r1 = p223ka.d.f62653a
            android.content.Context r1 = r0.mCtx
            q8.W2 r2 = r0.mBindingComp
            java.lang.Boolean r7 = r17.hasSeeAll()
            r3 = r17
            r5 = r18
            r6 = r19
            r8 = r20
            ka.d.a.a(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            return r9
        L67:
            ai.t r1 = p223ka.d.f62653a
            android.content.Context r1 = r0.mCtx
            java.lang.Boolean r2 = r3.hasSeeAll()
            F7.m r4 = new F7.m
            r7 = 7
            r4.<init>(r0, r7)
            java.lang.String r7 = "ctx"
            kotlin.jvm.internal.l.g(r1, r7)
            java.lang.String r7 = "viewCtrl"
            kotlin.jvm.internal.l.g(r5, r7)
            com.apple.android.music.mediaapi.models.internals.Attributes r7 = r3.getAttributes()
            if (r7 == 0) goto L8a
            java.lang.String r7 = r7.getKind()
            goto L8b
        L8a:
            r7 = r9
        L8b:
            java.lang.String r8 = "concerts-for-you"
            boolean r7 = kotlin.jvm.internal.l.c(r7, r8)
            r8 = 0
            r10 = 1
            if (r7 != 0) goto Lac
            com.apple.android.music.mediaapi.models.internals.Attributes r7 = r3.getAttributes()
            if (r7 == 0) goto La0
            java.lang.String r7 = r7.getKind()
            goto La1
        La0:
            r7 = r9
        La1:
            java.lang.String r11 = "MusicConcertsEmptyShelf"
            boolean r7 = kotlin.jvm.internal.l.c(r7, r11)
            if (r7 == 0) goto Laa
            goto Lac
        Laa:
            r7 = r8
            goto Lad
        Lac:
            r7 = r10
        Lad:
            if (r7 == 0) goto L10e
            java.lang.String r11 = p202ja.r.c()
            int r12 = r11.length()
            if (r12 <= 0) goto Lba
            goto Lbb
        Lba:
            r11 = r9
        Lbb:
            java.lang.Boolean r12 = p202ja.r.f60914o
            if (r12 == 0) goto Lc4
            boolean r12 = r12.booleanValue()
            goto Lec
        Lc4:
            ja.r r12 = p202ja.r.f60901a
            monitor-enter(r12)
            java.lang.Boolean r13 = p202ja.r.f60914o     // Catch: java.lang.Throwable -> Ld2
            if (r13 == 0) goto Ld4
            boolean r13 = r13.booleanValue()     // Catch: java.lang.Throwable -> Ld2
            monitor-exit(r12)
            r12 = r13
            goto Lec
        Ld2:
            r0 = move-exception
            goto L10c
        Ld4:
            Xj.c r13 = Nj.Y.f13596a     // Catch: java.lang.Throwable -> Ld2
            Xj.b r13 = Xj.b.f26480b     // Catch: java.lang.Throwable -> Ld2
            ja.s r14 = new ja.s     // Catch: java.lang.Throwable -> Ld2
            r15 = 2
            r14.<init>(r15, r9)     // Catch: java.lang.Throwable -> Ld2
            java.lang.Object r13 = Nj.C1699g.d(r13, r14)     // Catch: java.lang.Throwable -> Ld2
            java.lang.Boolean r13 = (java.lang.Boolean) r13     // Catch: java.lang.Throwable -> Ld2
            boolean r14 = r13.booleanValue()     // Catch: java.lang.Throwable -> Ld2
            p202ja.r.f60914o = r13     // Catch: java.lang.Throwable -> Ld2
            monitor-exit(r12)
            r12 = r14
        Lec:
            if (r12 == 0) goto L108
            com.apple.android.music.utils.i r12 = com.apple.android.music.utils.C4153i.f51285a
            r12.getClass()
            java.lang.String r12 = "android.permission.ACCESS_COARSE_LOCATION"
            int r12 = p235l2.a.a(r1, r12)
            if (r12 != 0) goto Lfd
            r12 = r10
            goto Lfe
        Lfd:
            r12 = r8
        Lfe:
            if (r12 == 0) goto L104
            r8 = 2131231774(0x7f08041e, float:1.8079639E38)
            goto L10f
        L104:
            p202ja.r.h(r9, r9)
            goto L10f
        L108:
            r8 = 2131232062(0x7f08053e, float:1.8080223E38)
            goto L10f
        L10c:
            monitor-exit(r12)
            throw r0
        L10e:
            r11 = r9
        L10f:
            com.apple.android.music.G0 r12 = new com.apple.android.music.G0
            r12.<init>()
            java.lang.String r13 = r3.getId()
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            java.lang.String r15 = "recommendation:"
            r14.<init>(r15)
            r14.append(r13)
            java.lang.String r13 = ":title"
            r14.append(r13)
            java.lang.String r13 = r14.toString()
            r12.p(r13)
            java.lang.Boolean r13 = java.lang.Boolean.TRUE
            boolean r14 = kotlin.jvm.internal.l.c(r2, r13)
            if (r14 == 0) goto L13b
            android.text.SpannableString r6 = ka.d.a.j(r1, r6)
            goto L145
        L13b:
            android.text.SpannableString r14 = new android.text.SpannableString
            if (r6 != 0) goto L141
            java.lang.String r6 = " "
        L141:
            r14.<init>(r6)
            r6 = r14
        L145:
            r10 = r20 ^ 1
            r12.t()
            r12.f38000y = r10
            r12.t()
            r12.l = r6
            java.lang.String r6 = r3.getSubtitle()
            r12.t()
            r12.f37999x = r6
            r12.t()
            r12.f37996L = r11
            r12.t()
            r12.f37997M = r8
            boolean r6 = kotlin.jvm.internal.l.c(r2, r13)
            if (r6 == 0) goto L170
            com.apple.android.music.search.fragments.viewpager.r r6 = new com.apple.android.music.search.fragments.viewpager.r
            r6.<init>(r3, r5, r1)
            goto L171
        L170:
            r6 = r9
        L171:
            r12.t()
            if (r6 != 0) goto L179
            r12.f37995H = r9
            goto L180
        L179:
            com.airbnb.epoxy.q0 r1 = new com.airbnb.epoxy.q0
            r1.<init>(r6)
            r12.f37995H = r1
        L180:
            ka.b r1 = new ka.b
            r1.<init>(r2, r3, r7, r4)
            r12.t()
            r12.f37998k = r1
            r0.add(r12)
            return r9
    }

    public static /* synthetic */ N8.c.b addSectionHeader$default(com.apple.android.music.listennow.ListenNowEpoxyController r0, com.apple.android.music.mediaapi.models.Recommendation r1, com.apple.android.music.common.S0 r2, java.lang.String r3, boolean r4, int r5, java.lang.Object r6) {
            r6 = r5 & 4
            if (r6 == 0) goto L8
            java.lang.String r3 = r1.getTitle()
        L8:
            r5 = r5 & 8
            if (r5 == 0) goto Ld
            r4 = 1
        Ld:
            N8.c$b r0 = r0.addSectionHeader(r1, r2, r3, r4)
            return r0
    }

    private static final kotlin.Unit addSectionHeader$lambda$24(com.apple.android.music.listennow.ListenNowEpoxyController r0) {
            oi.a<kotlin.Unit> r0 = r0.onShowLocationPicker
            r0.invoke()
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private final void animateLiveBadgingExpiration(android.view.View r13) {
            r12 = this;
            r12 = 0
            r13.setVisibility(r12)
            int r0 = r13.getWidth()
            float r0 = (float) r0
            r1 = 1073741824(0x40000000, float:2.0)
            float r0 = r0 / r1
            r13.setPivotX(r0)
            int r0 = r13.getHeight()
            float r0 = (float) r0
            float r0 = r0 / r1
            r13.setPivotY(r0)
            android.animation.AnimatorSet r0 = new android.animation.AnimatorSet
            r0.<init>()
            android.util.Property r1 = android.view.View.SCALE_X
            float r2 = r13.getScaleX()
            r3 = 1066192077(0x3f8ccccd, float:1.1)
            r4 = 2
            float[] r5 = new float[r4]
            r5[r12] = r2
            r2 = 1
            r5[r2] = r3
            android.animation.PropertyValuesHolder r5 = android.animation.PropertyValuesHolder.ofFloat(r1, r5)
            android.util.Property r6 = android.view.View.SCALE_Y
            float r7 = r13.getScaleY()
            float[] r8 = new float[r4]
            r8[r12] = r7
            r8[r2] = r3
            android.animation.PropertyValuesHolder r3 = android.animation.PropertyValuesHolder.ofFloat(r6, r8)
            android.animation.PropertyValuesHolder[] r3 = new android.animation.PropertyValuesHolder[]{r5, r3}
            android.animation.ObjectAnimator r3 = android.animation.ObjectAnimator.ofPropertyValuesHolder(r13, r3)
            android.view.animation.PathInterpolator r5 = new android.view.animation.PathInterpolator
            r7 = 1048576000(0x3e800000, float:0.25)
            r8 = 1036831949(0x3dcccccd, float:0.1)
            r9 = 1065353216(0x3f800000, float:1.0)
            r5.<init>(r7, r8, r7, r9)
            r3.setInterpolator(r5)
            r10 = 750(0x2ee, double:3.705E-321)
            r3.setDuration(r10)
            kotlin.Unit r5 = kotlin.Unit.f62964a
            r5 = 0
            float[] r8 = new float[r2]
            r8[r12] = r5
            android.animation.PropertyValuesHolder r1 = android.animation.PropertyValuesHolder.ofFloat(r1, r8)
            float[] r8 = new float[r2]
            r8[r12] = r5
            android.animation.PropertyValuesHolder r6 = android.animation.PropertyValuesHolder.ofFloat(r6, r8)
            android.animation.PropertyValuesHolder[] r1 = new android.animation.PropertyValuesHolder[]{r1, r6}
            android.animation.ObjectAnimator r1 = android.animation.ObjectAnimator.ofPropertyValuesHolder(r13, r1)
            android.view.animation.PathInterpolator r6 = new android.view.animation.PathInterpolator
            r8 = 1045220557(0x3e4ccccd, float:0.2)
            r6.<init>(r7, r5, r9, r8)
            r1.setInterpolator(r6)
            r5 = 250(0xfa, double:1.235E-321)
            r1.setDuration(r5)
            android.animation.Animator[] r4 = new android.animation.Animator[r4]
            r4[r12] = r3
            r4[r2] = r1
            r0.playSequentially(r4)
            com.apple.android.music.listennow.ListenNowEpoxyController$e r12 = new com.apple.android.music.listennow.ListenNowEpoxyController$e
            r12.<init>(r13)
            r0.addListener(r12)
            r0.start()
            return
    }

    private final void animateLiveBadgingTransition(android.view.View r13, android.view.View r14) {
            r12 = this;
            r0 = 1
            r1 = 0
            r2 = 2
            android.content.Context r3 = r12.mCtx
            android.content.res.Resources r3 = r3.getResources()
            r4 = 2131165499(0x7f07013b, float:1.7945217E38)
            float r3 = r3.getDimension(r4)
            java.lang.String r4 = p202ja.C5107c.b()
            android.content.Context r12 = r12.mCtx
            r5 = 2132019482(0x7f14091a, float:1.96773E38)
            java.lang.String r12 = r12.getString(r5)
            boolean r12 = r4.equals(r12)
            r4 = 250(0xfa, double:1.235E-321)
            if (r12 == 0) goto Ldd
            r14.setVisibility(r1)
            int r12 = r14.getWidth()
            float r12 = (float) r12
            r6 = 1073741824(0x40000000, float:2.0)
            float r12 = r12 / r6
            r14.setPivotX(r12)
            float r12 = (float) r2
            float r3 = r3 / r12
            r14.setPivotY(r3)
            r12 = 4
            r13.setVisibility(r12)
            int r12 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r1)
            int r7 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r1)
            r13.measure(r12, r7)
            int r12 = r13.getMeasuredWidth()
            float r12 = (float) r12
            float r12 = r12 / r6
            r13.setPivotX(r12)
            r13.setPivotY(r3)
            android.animation.AnimatorSet r12 = new android.animation.AnimatorSet
            r12.<init>()
            android.util.Property r3 = android.view.View.SCALE_X
            float r6 = r14.getScaleX()
            r7 = 1066192077(0x3f8ccccd, float:1.1)
            float[] r8 = new float[r2]
            r8[r1] = r6
            r8[r0] = r7
            android.animation.PropertyValuesHolder r6 = android.animation.PropertyValuesHolder.ofFloat(r3, r8)
            android.util.Property r8 = android.view.View.SCALE_Y
            float r9 = r14.getScaleY()
            float[] r10 = new float[r2]
            r10[r1] = r9
            r10[r0] = r7
            android.animation.PropertyValuesHolder r7 = android.animation.PropertyValuesHolder.ofFloat(r8, r10)
            android.animation.PropertyValuesHolder[] r6 = new android.animation.PropertyValuesHolder[]{r6, r7}
            android.animation.ObjectAnimator r6 = android.animation.ObjectAnimator.ofPropertyValuesHolder(r14, r6)
            android.view.animation.PathInterpolator r7 = new android.view.animation.PathInterpolator
            r9 = 1048576000(0x3e800000, float:0.25)
            r10 = 1036831949(0x3dcccccd, float:0.1)
            r11 = 1065353216(0x3f800000, float:1.0)
            r7.<init>(r9, r10, r9, r11)
            r6.setInterpolator(r7)
            r6.setDuration(r4)
            com.apple.android.music.listennow.ListenNowEpoxyController$f r4 = new com.apple.android.music.listennow.ListenNowEpoxyController$f
            r4.<init>(r14)
            r6.addListener(r4)
            kotlin.Unit r14 = kotlin.Unit.f62964a
            float[] r14 = new float[r2]
            r14 = {x013c: FILL_ARRAY_DATA , data: [1066192077, 1065353216} // fill-array
            android.animation.PropertyValuesHolder r14 = android.animation.PropertyValuesHolder.ofFloat(r3, r14)
            float[] r3 = new float[r2]
            r3 = {x0144: FILL_ARRAY_DATA , data: [1066192077, 1065353216} // fill-array
            android.animation.PropertyValuesHolder r3 = android.animation.PropertyValuesHolder.ofFloat(r8, r3)
            android.animation.PropertyValuesHolder[] r14 = new android.animation.PropertyValuesHolder[]{r14, r3}
            android.animation.ObjectAnimator r14 = android.animation.ObjectAnimator.ofPropertyValuesHolder(r13, r14)
            android.view.animation.OvershootInterpolator r3 = new android.view.animation.OvershootInterpolator
            r4 = 1082130432(0x40800000, float:4.0)
            r3.<init>(r4)
            r14.setInterpolator(r3)
            r3 = 325(0x145, double:1.606E-321)
            r14.setDuration(r3)
            com.apple.android.music.listennow.ListenNowEpoxyController$g r3 = new com.apple.android.music.listennow.ListenNowEpoxyController$g
            r3.<init>(r13)
            r14.addListener(r3)
            android.animation.Animator[] r13 = new android.animation.Animator[r2]
            r13[r1] = r6
            r13[r0] = r14
            r12.playSequentially(r13)
            r12.start()
            return
        Ldd:
            r14.setVisibility(r1)
            r14.setPivotY(r3)
            r12 = 0
            r13.setPivotY(r12)
            r3 = -1028390912(0xffffffffc2b40000, float:-90.0)
            r13.setRotationX(r3)
            android.animation.AnimatorSet r3 = new android.animation.AnimatorSet
            r3.<init>()
            android.util.Property r6 = android.view.View.ROTATION_X
            float[] r7 = new float[r2]
            r7 = {x014c: FILL_ARRAY_DATA , data: [0, -1028390912} // fill-array
            android.animation.ObjectAnimator r7 = android.animation.ObjectAnimator.ofFloat(r14, r6, r7)
            r8 = 1000(0x3e8, double:4.94E-321)
            r7.setDuration(r8)
            android.view.animation.AccelerateInterpolator r10 = new android.view.animation.AccelerateInterpolator
            r10.<init>()
            r7.setInterpolator(r10)
            kotlin.Unit r10 = kotlin.Unit.f62964a
            float r10 = r13.getRotationX()
            float[] r11 = new float[r2]
            r11[r1] = r10
            r11[r0] = r12
            android.animation.ObjectAnimator r12 = android.animation.ObjectAnimator.ofFloat(r13, r6, r11)
            r12.setStartDelay(r4)
            r12.setDuration(r8)
            android.view.animation.BounceInterpolator r13 = new android.view.animation.BounceInterpolator
            r13.<init>()
            r12.setInterpolator(r13)
            android.animation.Animator[] r13 = new android.animation.Animator[r2]
            r13[r1] = r7
            r13[r0] = r12
            r3.playSequentially(r13)
            com.apple.android.music.listennow.ListenNowEpoxyController$h r12 = new com.apple.android.music.listennow.ListenNowEpoxyController$h
            r12.<init>(r14)
            r3.addListener(r12)
            r3.start()
            return
    }

    private final void animateLiveBadgingUpdate(android.widget.TextView r18, java.lang.String r19, java.lang.String r20) {
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = r19
            r3 = r20
            r4 = 1
            r5 = 0
            r6 = 2
            android.content.Context r7 = r0.mCtx
            android.content.res.Resources r7 = r7.getResources()
            r8 = 2131165499(0x7f07013b, float:1.7945217E38)
            float r7 = r7.getDimension(r8)
            java.lang.String r8 = p202ja.C5107c.b()
            android.content.Context r0 = r0.mCtx
            r9 = 2132019482(0x7f14091a, float:1.96773E38)
            java.lang.String r0 = r0.getString(r9)
            boolean r0 = r8.equals(r0)
            r8 = 250(0xfa, double:1.235E-321)
            if (r0 == 0) goto Lb7
            android.animation.AnimatorSet r0 = new android.animation.AnimatorSet
            r0.<init>()
            android.util.Property r10 = android.view.View.SCALE_X
            float r11 = r1.getScaleX()
            r12 = 1066192077(0x3f8ccccd, float:1.1)
            float[] r13 = new float[r6]
            r13[r5] = r11
            r13[r4] = r12
            android.animation.PropertyValuesHolder r11 = android.animation.PropertyValuesHolder.ofFloat(r10, r13)
            android.util.Property r13 = android.view.View.SCALE_Y
            float r14 = r1.getScaleY()
            float[] r15 = new float[r6]
            r15[r5] = r14
            r15[r4] = r12
            android.animation.PropertyValuesHolder r12 = android.animation.PropertyValuesHolder.ofFloat(r13, r15)
            android.animation.PropertyValuesHolder[] r11 = new android.animation.PropertyValuesHolder[]{r11, r12}
            android.animation.ObjectAnimator r11 = android.animation.ObjectAnimator.ofPropertyValuesHolder(r1, r11)
            android.view.animation.PathInterpolator r12 = new android.view.animation.PathInterpolator
            r14 = 1048576000(0x3e800000, float:0.25)
            r15 = 1036831949(0x3dcccccd, float:0.1)
            r16 = r5
            r5 = 1065353216(0x3f800000, float:1.0)
            r12.<init>(r14, r15, r14, r5)
            r11.setInterpolator(r12)
            r11.setDuration(r8)
            com.apple.android.music.listennow.ListenNowEpoxyController$i r8 = new com.apple.android.music.listennow.ListenNowEpoxyController$i
            r8.<init>(r7, r1, r2)
            r11.addListener(r8)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            float[] r2 = new float[r4]
            r2[r16] = r5
            android.animation.PropertyValuesHolder r2 = android.animation.PropertyValuesHolder.ofFloat(r10, r2)
            float[] r8 = new float[r4]
            r8[r16] = r5
            android.animation.PropertyValuesHolder r5 = android.animation.PropertyValuesHolder.ofFloat(r13, r8)
            android.animation.PropertyValuesHolder[] r2 = new android.animation.PropertyValuesHolder[]{r2, r5}
            android.animation.ObjectAnimator r2 = android.animation.ObjectAnimator.ofPropertyValuesHolder(r1, r2)
            android.view.animation.OvershootInterpolator r5 = new android.view.animation.OvershootInterpolator
            r8 = 1082130432(0x40800000, float:4.0)
            r5.<init>(r8)
            r2.setInterpolator(r5)
            r8 = 325(0x145, double:1.606E-321)
            r2.setDuration(r8)
            com.apple.android.music.listennow.ListenNowEpoxyController$j r5 = new com.apple.android.music.listennow.ListenNowEpoxyController$j
            r5.<init>(r7, r1, r3)
            r2.addListener(r5)
            android.animation.Animator[] r1 = new android.animation.Animator[r6]
            r1[r16] = r11
            r1[r4] = r2
            r0.playSequentially(r1)
            r0.start()
            return
        Lb7:
            r16 = r5
            android.animation.AnimatorSet r0 = new android.animation.AnimatorSet
            r0.<init>()
            android.util.Property r5 = android.view.View.ROTATION_X
            float[] r10 = new float[r6]
            r10 = {x010c: FILL_ARRAY_DATA , data: [0, -1028390912} // fill-array
            android.animation.ObjectAnimator r10 = android.animation.ObjectAnimator.ofFloat(r1, r5, r10)
            r11 = 1000(0x3e8, double:4.94E-321)
            r10.setDuration(r11)
            android.view.animation.AccelerateInterpolator r13 = new android.view.animation.AccelerateInterpolator
            r13.<init>()
            r10.setInterpolator(r13)
            com.apple.android.music.listennow.ListenNowEpoxyController$k r13 = new com.apple.android.music.listennow.ListenNowEpoxyController$k
            r13.<init>(r7, r1, r2)
            r10.addListener(r13)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            float[] r2 = new float[r6]
            r2 = {x0114: FILL_ARRAY_DATA , data: [-1028390912, 0} // fill-array
            android.animation.ObjectAnimator r2 = android.animation.ObjectAnimator.ofFloat(r1, r5, r2)
            r2.setStartDelay(r8)
            r2.setDuration(r11)
            android.view.animation.BounceInterpolator r5 = new android.view.animation.BounceInterpolator
            r5.<init>()
            r2.setInterpolator(r5)
            com.apple.android.music.listennow.ListenNowEpoxyController$l r5 = new com.apple.android.music.listennow.ListenNowEpoxyController$l
            r5.<init>(r1, r3)
            r2.addListener(r5)
            android.animation.Animator[] r1 = new android.animation.Animator[r6]
            r1[r16] = r10
            r1[r4] = r2
            r0.playSequentially(r1)
            r0.start()
            return
    }

    public static /* synthetic */ p308oi.l b(androidx.lifecycle.C r0, com.apple.android.music.listennow.ListenNowEpoxyController r1) {
            oi.l r0 = debouncedLookupInflectionPoints_delegate$lambda$0(r0, r1)
            return r0
    }

    private final void buildCircleCoverShelf(com.apple.android.music.mediaapi.models.Recommendation r17, int r18, com.apple.android.music.common.S0 r19) {
            r16 = this;
            r3 = 0
            r4 = 0
            r5 = 12
            r6 = 0
            r0 = r16
            r1 = r17
            r2 = r19
            N8.c$b r4 = addSectionHeader$default(r0, r1, r2, r3, r4, r5, r6)
            java.util.Map r1 = r17.getRelationships()
            if (r1 == 0) goto L185
            java.lang.String r2 = "contents"
            java.lang.Object r1 = r1.get(r2)
            com.apple.android.music.mediaapi.models.internals.Relationship r1 = (com.apple.android.music.mediaapi.models.internals.Relationship) r1
            if (r1 == 0) goto L185
            com.apple.android.music.mediaapi.models.MediaEntity[] r6 = r1.getEntities()
            if (r6 == 0) goto L185
            com.apple.android.music.listennow.ListenNowEpoxyController$n r7 = new com.apple.android.music.listennow.ListenNowEpoxyController$n
            r7.<init>(r0)
            java.lang.String r1 = r17.getId()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r8 = "recommendation:"
            r2.<init>(r8)
            r2.append(r1)
            java.lang.String r1 = ":carousel"
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            r7.p(r1)
            android.content.Context r1 = r0.mCtx
            android.content.res.Resources r1 = r1.getResources()
            r2 = 2131427361(0x7f0b0021, float:1.8476336E38)
            int r1 = r1.getInteger(r2)
            float r1 = (float) r1
            r7.G(r1)
            int r1 = r0.peek
            r7.L(r1)
            com.airbnb.epoxy.Carousel$b r9 = new com.airbnb.epoxy.Carousel$b
            int r10 = r0.endSpacing
            android.content.Context r1 = r0.mCtx
            android.content.res.Resources r1 = r1.getResources()
            r2 = 2131166668(0x7f0705cc, float:1.7947588E38)
            int r11 = r1.getDimensionPixelSize(r2)
            int r12 = r0.endSpacing
            android.content.Context r1 = r0.mCtx
            android.content.res.Resources r1 = r1.getResources()
            r2 = 2131165701(0x7f070205, float:1.7945627E38)
            int r13 = r1.getDimensionPixelSize(r2)
            int r14 = r0.itemSpacing
            r9.<init>(r10, r11, r12, r13, r14)
            r7.K(r9)
            java.lang.String r1 = r17.getId()
            r7.E(r1)
            c8.c r1 = r0.mEpoxyVisRegistry
            java.lang.String r2 = "registry"
            kotlin.jvm.internal.l.g(r1, r2)
            c8.b r5 = new c8.b
            r5.<init>(r1)
            r1 = 20
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r5.f37431k = r1
            com.apple.android.music.listennow.d r0 = new com.apple.android.music.listennow.d
            r1 = r16
            r2 = r17
            r3 = r18
            r0.<init>(r1, r2, r3, r4, r5)
            r15 = r2
            r2 = r0
            r0 = r1
            r1 = r15
            r7.H(r2)
            I6.t r2 = new I6.t
            r3 = 4
            r2.<init>(r5, r3)
            r7.I(r2)
            com.apple.android.music.listennow.e r2 = new com.apple.android.music.listennow.e
            r3 = r18
            r2.<init>(r0, r1, r3, r4)
            r7.J(r2)
            r1.getId()
            r1.getTitle()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            int r3 = r6.length
            r4 = 0
        Lcf:
            if (r4 >= r3) goto L17f
            r5 = r6[r4]
            com.apple.android.music.mediaapi.models.internals.Attributes r9 = r5.getAttributes()
            if (r9 == 0) goto L173
            com.apple.android.music.v1 r9 = new com.apple.android.music.v1
            r9.<init>()
            java.lang.String r10 = r1.getId()
            java.lang.String r11 = r5.getId()
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>(r8)
            r12.append(r10)
            java.lang.String r10 = ":relationship:"
            r12.append(r10)
            r12.append(r11)
            java.lang.String r10 = r12.toString()
            r9.p(r10)
            java.lang.String r10 = r5.getTitle()
            r9.t()
            r9.f51511Q = r10
            boolean r10 = r5.isExplicit()
            r9.t()
            r9.f51517Y = r10
            boolean r10 = com.apple.android.music.collection.mediaapi.controller.b.c.g(r5)
            r9.t()
            r9.f51518Z = r10
            java.lang.String r10 = r5.getImageUrl()
            r9.t()
            r9.f51525y = r10
            java.lang.String r10 = r5.getArtworkBGColor()
            r9.t()
            r9.f51508H = r10
            int r10 = r5.getContentType()
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            r9.t()
            r9.f51514V = r10
            int r10 = r5.getContentType()
            r11 = 6
            if (r10 != r11) goto L141
            com.apple.android.music.i0 r10 = com.apple.android.music.EnumC3607i0.CIRCLE
            goto L143
        L141:
            com.apple.android.music.i0 r10 = com.apple.android.music.EnumC3607i0.SQUARE
        L143:
            r9.t()
            r9.f51510M = r10
            float r10 = r5.getImageAspectRatio()
            r9.t()
            r9.f51515W = r10
            com.apple.android.music.listennow.ListenNowEpoxyController$m r10 = new com.apple.android.music.listennow.ListenNowEpoxyController$m
            r11 = r19
            r10.<init>(r5, r1, r0, r11)
            r9.t()
            r9.f51523k = r10
            G8.w r10 = new G8.w
            r12 = 5
            r10.<init>(r0, r12)
            r9.t()
            r9.l = r10
            J4.T0 r10 = new J4.T0
            r10.<init>(r5, r0, r1)
            r9.t()
            r9.f51524x = r10
            goto L176
        L173:
            r11 = r19
            r9 = 0
        L176:
            if (r9 == 0) goto L17b
            r2.add(r9)
        L17b:
            int r4 = r4 + 1
            goto Lcf
        L17f:
            r7.F(r2)
            r0.add(r7)
        L185:
            return
    }

    private static final void buildCircleCoverShelf$lambda$87$lambda$84$lambda$73(com.apple.android.music.listennow.ListenNowEpoxyController r0, com.apple.android.music.mediaapi.models.Recommendation r1, int r2, N8.c.b r3, com.airbnb.epoxy.M r4, p054c8.a r5, com.apple.android.music.common.recyclerview.AbsolutePeekCarousel r6, int r7) {
            if (r6 == 0) goto L8
            r4.c(r6)
            r4.a(r6)
        L8:
            r0.logRecommendationImpression(r1, r2, r3)
            return
    }

    private static final void buildCircleCoverShelf$lambda$87$lambda$84$lambda$75(com.airbnb.epoxy.M r0, p054c8.a r1, com.apple.android.music.common.recyclerview.AbsolutePeekCarousel r2) {
            if (r2 == 0) goto L5
            r0.c(r2)
        L5:
            return
    }

    private static final void buildCircleCoverShelf$lambda$87$lambda$84$lambda$76(com.apple.android.music.listennow.ListenNowEpoxyController r0, com.apple.android.music.mediaapi.models.Recommendation r1, int r2, N8.c.b r3, p054c8.a r4, com.apple.android.music.common.recyclerview.AbsolutePeekCarousel r5, int r6) {
            if (r6 != 0) goto L5
            r0.logRecommendationImpression(r1, r2, r3)
        L5:
            return
    }

    private static final void buildCircleCoverShelf$lambda$87$lambda$84$lambda$83$lambda$82$lambda$79(com.apple.android.music.listennow.ListenNowEpoxyController r1, com.apple.android.music.v1 r2, com.airbnb.epoxy.AbstractC3235l.a r3) {
            r2 = 0
            if (r3 == 0) goto L6
            androidx.databinding.ViewDataBinding r3 = r3.f37500a
            goto L7
        L6:
            r3 = r2
        L7:
            boolean r0 = r3 instanceof p338q8.Me
            if (r0 == 0) goto Le
            r2 = r3
            q8.Me r2 = (p338q8.Me) r2
        Le:
            if (r2 == 0) goto L2b
            androidx.constraintlayout.widget.ConstraintLayout r3 = r2.f70586c0
            android.view.ViewGroup$LayoutParams r3 = r3.getLayoutParams()
            android.content.Context r1 = r1.mCtx
            android.content.res.Resources r1 = r1.getResources()
            r0 = 2131427343(0x7f0b000f, float:1.84763E38)
            int r1 = r1.getInteger(r0)
            r3.height = r1
            com.apple.android.music.common.views.CustomTextView r1 = r2.f70585b0
            r2 = 0
            r1.setVisibility(r2)
        L2b:
            return
    }

    private static final void buildCircleCoverShelf$lambda$87$lambda$84$lambda$83$lambda$82$lambda$81(com.apple.android.music.mediaapi.models.MediaEntity r7, com.apple.android.music.listennow.ListenNowEpoxyController r8, com.apple.android.music.mediaapi.models.Recommendation r9, com.apple.android.music.v1 r10, com.airbnb.epoxy.AbstractC3235l.a r11, int r12) {
            r10 = 0
            if (r11 == 0) goto L6
            androidx.databinding.ViewDataBinding r11 = r11.f37500a
            goto L7
        L6:
            r11 = r10
        L7:
            boolean r0 = r11 instanceof p338q8.Me
            if (r0 == 0) goto Le
            q8.Me r11 = (p338q8.Me) r11
            goto Lf
        Le:
            r11 = r10
        Lf:
            if (r11 == 0) goto L77
            r7.getTitle()
            r7.getId()
            r0 = 5
            if (r12 == r0) goto L2a
            r10 = 6
            if (r12 == r10) goto L1e
            goto L77
        L1e:
            N8.d r8 = r8.impressionLogger
            if (r8 == 0) goto L77
            java.lang.String r9 = r9.getId()
            r8.i(r7, r9)
            return
        L2a:
            N8.d r12 = r8.impressionLogger
            if (r12 == 0) goto L37
            java.lang.String r0 = r9.getId()
            N8.c r12 = r12.d(r7, r0)
            goto L38
        L37:
            r12 = r10
        L38:
            if (r12 != 0) goto L74
            r12 = 2131363718(0x7f0a0786, float:1.8347253E38)
            android.view.View r0 = r11.f30564d
            java.lang.Object r12 = r0.getTag(r12)
            boolean r0 = r12 instanceof java.lang.Integer
            if (r0 == 0) goto L4a
            r10 = r12
            java.lang.Integer r10 = (java.lang.Integer) r10
        L4a:
            if (r10 == 0) goto L52
            int r10 = r10.intValue()
        L50:
            r2 = r10
            goto L54
        L52:
            r10 = -1
            goto L50
        L54:
            java.lang.String r4 = r9.getId()
            java.lang.String r3 = "ShelfItem"
            r5 = 0
            android.view.View r1 = r11.f30564d
            r6 = 96
            r0 = r7
            N8.c$b r7 = com.apple.android.music.metrics.c.c(r0, r1, r2, r3, r4, r5, r6)
            N8.d r8 = r8.impressionLogger
            if (r8 == 0) goto L77
            N8.c r7 = r7.a()
            java.lang.String r9 = r9.getId()
            r8.k(r7, r9)
            return
        L74:
            r12.a()
        L77:
            return
    }

    private final void buildConcertTooltip(com.apple.android.music.mediaapi.models.Recommendation r5, boolean r6, int r7, N8.c.b r8) {
            r4 = this;
            android.content.Context r0 = r4.mCtx
            android.content.res.Resources r0 = r0.getResources()
            r1 = 2131165498(0x7f07013a, float:1.7945215E38)
            int r0 = r0.getDimensionPixelSize(r1)
            float r0 = (float) r0
            com.apple.android.music.listennow.ListenNowEpoxyController$c r1 = r4.getConcertTooltipConfig(r5)
            if (r1 != 0) goto L15
            return
        L15:
            com.apple.android.music.O r2 = new com.apple.android.music.O
            r2.<init>()
            java.lang.String r3 = "concert_tooltip_item"
            r2.p(r3)
            r2.t()
            java.lang.String r3 = r1.f44986b
            r2.f38133y = r3
            r2.t()
            java.lang.String r3 = r1.f44987c
            r2.f38127H = r3
            r2.t()
            java.lang.String r1 = r1.f44988d
            r2.f38128L = r1
            android.content.Context r1 = r4.mCtx
            r3 = 2131100658(0x7f0603f2, float:1.7813704E38)
            int r1 = r1.getColor(r3)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r2.t()
            r2.f38132x = r1
            r1 = r6 ^ 1
            r2.t()
            r2.f38129M = r1
            if (r6 == 0) goto L51
            r6 = 0
            goto L54
        L51:
            r6 = 2131231994(0x7f0804fa, float:1.8080085E38)
        L54:
            r2.t()
            r2.f38130Q = r6
            r2.t()
            r2.l = r0
            com.apple.android.music.listennow.ListenNowEpoxyController$o r6 = new com.apple.android.music.listennow.ListenNowEpoxyController$o
            r6.<init>(r4, r5, r7, r8)
            r2.t()
            r2.f38131k = r6
            r4.add(r2)
            return
    }

    private final void buildFriendsUpsell(com.apple.android.music.mediaapi.models.Recommendation r8, int r9, com.apple.android.music.common.S0 r10) {
            r7 = this;
            ja.E0 r0 = p202ja.T0.e()
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            O2.e$a<java.lang.Boolean> r2 = p202ja.T0.f60561d
            java.lang.Object r0 = r0.d(r2, r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto Lb9
            com.apple.android.music.listennow.ListenNowEpoxyController$p r0 = new com.apple.android.music.listennow.ListenNowEpoxyController$p
            r0.<init>(r7)
            r10.l(r0)
            java.util.Map r0 = r8.getRelationships()
            if (r0 == 0) goto Lb9
            java.lang.String r1 = "contents"
            java.lang.Object r0 = r0.get(r1)
            com.apple.android.music.mediaapi.models.internals.Relationship r0 = (com.apple.android.music.mediaapi.models.internals.Relationship) r0
            if (r0 == 0) goto Lb9
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = r0.getEntities()
            if (r0 == 0) goto Lb9
            r8.getId()
            r8.getTitle()
            java.lang.Object r0 = p042bi.n.S(r0)
            r2 = r0
            com.apple.android.music.mediaapi.models.MediaEntity r2 = (com.apple.android.music.mediaapi.models.MediaEntity) r2
            if (r2 == 0) goto Lb9
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r2.getAttributes()
            if (r0 == 0) goto Lb9
            com.apple.android.music.K1 r0 = new com.apple.android.music.K1
            r0.<init>()
            java.lang.String r1 = r8.getId()
            java.lang.String r3 = r2.getId()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "recommendation:"
            r4.<init>(r5)
            r4.append(r1)
            java.lang.String r1 = ":relationship:"
            r4.append(r1)
            r4.append(r3)
            java.lang.String r1 = r4.toString()
            r0.p(r1)
            java.lang.String r1 = r2.getImageUrl()
            r0.t()
            r0.f38053x = r1
            java.lang.String r1 = r2.getTitle()
            r0.t()
            r0.f38054y = r1
            java.lang.String r1 = r2.getSubtitle()
            r0.t()
            r0.f38049H = r1
            java.lang.String r1 = r2.getAction()
            r0.t()
            r0.f38050L = r1
            int r1 = r2.getContentType()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.t()
            r0.f38051M = r1
            com.apple.android.music.listennow.ListenNowEpoxyController$q r1 = new com.apple.android.music.listennow.ListenNowEpoxyController$q
            r5 = r7
            r4 = r8
            r3 = r9
            r6 = r10
            r1.<init>(r2, r3, r4, r5, r6)
            r0.t()
            r0.f38052k = r1
            com.apple.android.music.listennow.ListenNowEpoxyController$r r7 = new com.apple.android.music.listennow.ListenNowEpoxyController$r
            r7.<init>(r2, r5, r4, r3)
            r0.t()
            r0.l = r7
            r5.add(r0)
        Lb9:
            return
    }

    private final void buildInContentConcertTooltip(com.apple.android.music.mediaapi.models.Recommendation r9, int r10, com.apple.android.music.common.S0 r11, p200j8.B r12) {
            r8 = this;
            boolean r0 = p200j8.w.c()
            if (r0 != 0) goto L7
            return
        L7:
            if (r12 == 0) goto Lb
            r12 = 1
            goto Lc
        Lb:
            r12 = 0
        Lc:
            java.lang.Boolean r0 = p202ja.r.f60916q
            if (r0 == 0) goto L15
            boolean r0 = r0.booleanValue()
            goto L3e
        L15:
            ja.r r1 = p202ja.r.f60901a
            monitor-enter(r1)
            java.lang.Boolean r0 = p202ja.r.f60916q     // Catch: java.lang.Throwable -> L22
            if (r0 == 0) goto L25
            boolean r0 = r0.booleanValue()     // Catch: java.lang.Throwable -> L22
            monitor-exit(r1)
            goto L3e
        L22:
            r0 = move-exception
            r8 = r0
            goto L53
        L25:
            Xj.c r0 = Nj.Y.f13596a     // Catch: java.lang.Throwable -> L22
            Xj.b r0 = Xj.b.f26480b     // Catch: java.lang.Throwable -> L22
            ja.t r2 = new ja.t     // Catch: java.lang.Throwable -> L22
            r3 = 2
            r4 = 0
            r2.<init>(r3, r4)     // Catch: java.lang.Throwable -> L22
            java.lang.Object r0 = Nj.C1699g.d(r0, r2)     // Catch: java.lang.Throwable -> L22
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch: java.lang.Throwable -> L22
            boolean r2 = r0.booleanValue()     // Catch: java.lang.Throwable -> L22
            p202ja.r.f60916q = r0     // Catch: java.lang.Throwable -> L22
            monitor-exit(r1)
            r0 = r2
        L3e:
            if (r12 != 0) goto L43
            if (r0 == 0) goto L43
            return
        L43:
            r6 = 12
            r7 = 0
            r4 = 0
            r5 = 0
            r1 = r8
            r2 = r9
            r3 = r11
            N8.c$b r8 = addSectionHeader$default(r1, r2, r3, r4, r5, r6, r7)
            r1.buildConcertTooltip(r2, r12, r10, r8)
            return
        L53:
            monitor-exit(r1)
            throw r8
    }

    private static final void buildModels$lambda$22$lambda$17(boolean r0, com.apple.android.music.C4193x0 r1, com.airbnb.epoxy.AbstractC3235l.a r2, int r3) {
            androidx.databinding.ViewDataBinding r1 = r2.f37500a
            boolean r2 = r1 instanceof p338q8.S8
            if (r2 == 0) goto L9
            q8.S8 r1 = (p338q8.S8) r1
            goto La
        L9:
            r1 = 0
        La:
            if (r1 == 0) goto L41
            if (r0 == 0) goto L41
            androidx.constraintlayout.widget.ConstraintLayout r0 = r1.f71088X
            int r2 = r0.getHeight()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r3 = 2131363972(0x7f0a0884, float:1.8347768E38)
            r0.setTag(r3, r2)
            java.lang.String r2 = "headerPageCListenNowContainer"
            kotlin.jvm.internal.l.f(r0, r2)
            android.view.ViewGroup$LayoutParams r2 = r0.getLayoutParams()
            if (r2 == 0) goto L39
            android.view.View r1 = r1.f30564d
            android.content.Context r1 = r1.getContext()
            int r1 = com.apple.android.music.utils.f1.d(r1)
            r2.height = r1
            r0.setLayoutParams(r2)
            return
        L39:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams"
            r0.<init>(r1)
            throw r0
        L41:
            return
    }

    private static final void buildModels$lambda$22$lambda$21(boolean r1, com.apple.android.music.C4193x0 r2, com.airbnb.epoxy.AbstractC3235l.a r3) {
            androidx.databinding.ViewDataBinding r2 = r3.f37500a
            boolean r3 = r2 instanceof p338q8.S8
            r0 = 0
            if (r3 == 0) goto La
            q8.S8 r2 = (p338q8.S8) r2
            goto Lb
        La:
            r2 = r0
        Lb:
            if (r2 == 0) goto L3e
            if (r1 == 0) goto L3e
            r1 = 2131363972(0x7f0a0884, float:1.8347768E38)
            androidx.constraintlayout.widget.ConstraintLayout r2 = r2.f71088X
            java.lang.Object r1 = r2.getTag(r1)
            boolean r3 = r1 instanceof java.lang.Integer
            if (r3 == 0) goto L1f
            r0 = r1
            java.lang.Integer r0 = (java.lang.Integer) r0
        L1f:
            if (r0 == 0) goto L3e
            int r1 = r0.intValue()
            java.lang.String r3 = "headerPageCListenNowContainer"
            kotlin.jvm.internal.l.f(r2, r3)
            android.view.ViewGroup$LayoutParams r3 = r2.getLayoutParams()
            if (r3 == 0) goto L36
            r3.height = r1
            r2.setLayoutParams(r3)
            return
        L36:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r2 = "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams"
            r1.<init>(r2)
            throw r1
        L3e:
            return
    }

    private final boolean buildPowerSwoosh(com.apple.android.music.mediaapi.models.Recommendation r51, java.util.Map<java.lang.String, ? extends java.util.List<com.apple.android.music.utils.C4175t0<java.lang.String, com.apple.android.music.mediaapi.models.SocialProfile>>> r52, java.util.Map<java.lang.String, com.apple.android.music.mediaapi.models.internals.InflectionPoints> r53, int r54, com.apple.android.music.common.S0 r55, boolean r56, boolean r57) {
            r50 = this;
            r14 = 1
            boolean r15 = r50.hasExplanations(r51)
            r3 = 0
            r4 = 1
            r5 = 4
            r6 = 0
            r0 = r50
            r1 = r51
            r2 = r55
            N8.c$b r4 = addSectionHeader$default(r0, r1, r2, r3, r4, r5, r6)
            r1 = r0
            java.util.Map r0 = r51.getRelationships()
            if (r0 == 0) goto Lb24
            java.lang.String r2 = "contents"
            java.lang.Object r0 = r0.get(r2)
            com.apple.android.music.mediaapi.models.internals.Relationship r0 = (com.apple.android.music.mediaapi.models.internals.Relationship) r0
            if (r0 == 0) goto Lb24
            com.apple.android.music.mediaapi.models.MediaEntity[] r7 = r0.getEntities()
            if (r7 == 0) goto Lb24
            com.apple.android.music.listennow.ListenNowEpoxyController$F r8 = new com.apple.android.music.listennow.ListenNowEpoxyController$F
            r8.<init>(r1)
            java.lang.String r0 = r51.getId()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r9 = "recommendation:"
            r2.<init>(r9)
            r2.append(r0)
            java.lang.String r0 = ":carousel"
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r8.p(r0)
            int r0 = r1.POWER_SWOOSH_ITEMS_ON_SCREEN
            float r0 = (float) r0
            r8.G(r0)
            android.content.Context r0 = r1.mCtx
            android.content.res.Resources r0 = r0.getResources()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            int r0 = r0.widthPixels
            int r2 = r1.endSpacing
            int r0 = r0 - r2
            int r2 = r1.peek
            int r0 = r0 - r2
            int r2 = r1.STANDARD_SWOOSH_ITEMS_ON_SCREEN
            int r3 = r1.itemSpacing
            int r3 = r3 * r2
            int r0 = r0 - r3
            float r0 = (float) r0
            float r2 = (float) r2
            float r0 = r0 / r2
            int r0 = p347qi.a.b(r0)
            android.util.TypedValue r2 = new android.util.TypedValue
            r2.<init>()
            android.content.Context r3 = r1.mCtx
            android.content.res.Resources r3 = r3.getResources()
            r5 = 2131166515(0x7f070533, float:1.7947278E38)
            r3.getValue(r5, r2, r14)
            float r2 = r2.getFloat()
            android.util.TypedValue r3 = new android.util.TypedValue
            r3.<init>()
            android.content.Context r5 = r1.mCtx
            android.content.res.Resources r5 = r5.getResources()
            r6 = 2131166514(0x7f070532, float:1.7947276E38)
            r5.getValue(r6, r3, r14)
            float r3 = r3.getFloat()
            int r5 = r1.peek
            float r5 = (float) r5
            float r0 = (float) r0
            float r0 = r0 * r2
            float r0 = r0 + r5
            int r2 = r1.itemSpacing
            float r2 = (float) r2
            float r2 = r2 * r3
            float r2 = r2 + r0
            int r0 = p347qi.a.b(r2)
            r8.L(r0)
            com.airbnb.epoxy.Carousel$b r17 = new com.airbnb.epoxy.Carousel$b
            int r0 = r1.endSpacing
            android.content.Context r2 = r1.mCtx
            android.content.res.Resources r2 = r2.getResources()
            r3 = 2131166513(0x7f070531, float:1.7947273E38)
            int r19 = r2.getDimensionPixelSize(r3)
            int r2 = r1.endSpacing
            android.content.Context r3 = r1.mCtx
            android.content.res.Resources r3 = r3.getResources()
            r5 = 2131166512(0x7f070530, float:1.7947271E38)
            int r21 = r3.getDimensionPixelSize(r5)
            int r3 = r1.itemSpacing
            r18 = r0
            r20 = r2
            r22 = r3
            r17.<init>(r18, r19, r20, r21, r22)
            r0 = r17
            r8.K(r0)
            java.lang.String r0 = r51.getId()
            r8.E(r0)
            c8.c r0 = r1.mEpoxyVisRegistry
            java.lang.String r2 = "registry"
            kotlin.jvm.internal.l.g(r0, r2)
            c8.b r5 = new c8.b
            r5.<init>(r0)
            r0 = 20
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r5.f37431k = r0
            com.apple.android.music.listennow.ListenNowEpoxyController$u r0 = new com.apple.android.music.listennow.ListenNowEpoxyController$u
            r2 = r51
            r3 = r54
            r0.<init>(r1, r2, r3, r4, r5)
            r3 = r2
            r8.H(r0)
            com.apple.android.music.listennow.ListenNowEpoxyController$v r0 = new com.apple.android.music.listennow.ListenNowEpoxyController$v
            r0.<init>(r5)
            r8.I(r0)
            com.apple.android.music.listennow.ListenNowEpoxyController$w r0 = new com.apple.android.music.listennow.ListenNowEpoxyController$w
            r2 = r54
            r0.<init>(r1, r3, r2, r4)
            r8.J(r0)
            r3.getId()
            r3.getTitle()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            int r2 = r7.length
            r4 = 0
            r17 = 0
        L123:
            if (r4 >= r2) goto Lb19
            r5 = r7[r4]
            Xa.b r6 = r1.mSocialBadging
            r13 = r52
            java.util.List r6 = r6.b(r5, r13)
            r10 = r53
            kotlin.Pair r20 = r1.checkForLiveEvent(r5, r10)
            java.lang.Object r21 = r20.getFirst()
            r22 = 16
            r11 = r21
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            r21 = r7
            boolean r7 = r11.booleanValue()
            java.lang.Object r20 = r20.getSecond()
            r14 = r20
            java.lang.String r14 = (java.lang.String) r14
            kotlin.jvm.internal.F r12 = new kotlin.jvm.internal.F
            r12.<init>()
            r24 = r8
            com.apple.android.music.mediaapi.models.internals.EditorialCard r8 = r5.getEditorialCard()
            r54 = r0
            com.apple.android.music.mediaapi.models.internals.EditorialVideo$Flavor r0 = com.apple.android.music.mediaapi.models.internals.EditorialVideo.Flavor.TALL_3x4
            boolean r25 = r5.hasEditorialVideo(r0)
            if (r25 != 0) goto L171
            r25 = r2
            com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor r2 = r0.getFallbackArt()
            boolean r2 = r5.hasEditorialArtwork(r2)
            if (r2 == 0) goto L16f
            goto L173
        L16f:
            r2 = 0
            goto L174
        L171:
            r25 = r2
        L173:
            r2 = 1
        L174:
            java.lang.String r10 = ":relationship:"
            r26 = -1
            if (r8 != 0) goto L17c
            if (r2 == 0) goto L18c
        L17c:
            r28 = r4
            r2 = r6
            r16 = r7
            r6 = r9
            r9 = r10
            r13 = r15
            r10 = 0
            r15 = 4
            r20 = 8
            r7 = r54
            goto L84f
        L18c:
            boolean r0 = C9.G.j(r5)
            if (r0 == 0) goto L1a5
            if (r56 == 0) goto L195
            goto L1a5
        L195:
            r11 = r54
            r28 = r4
            r45 = r9
            r13 = r15
            r10 = r24
            r12 = 0
            r17 = 1
            r20 = 8
            goto Lb01
        L1a5:
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r5.getAttributes()
            if (r0 == 0) goto L82e
            boolean r0 = r5.isVideo()
            if (r0 != 0) goto L82e
            boolean r0 = r5 instanceof com.apple.android.music.mediaapi.models.Playlist
            if (r0 == 0) goto L1bd
            r2 = r5
            com.apple.android.music.mediaapi.models.Playlist r2 = (com.apple.android.music.mediaapi.models.Playlist) r2
            java.lang.String r2 = r1.getChinTitle(r2)
            goto L1c1
        L1bd:
            java.lang.String r2 = r5.getTitle()
        L1c1:
            if (r0 == 0) goto L1cb
            r8 = r5
            com.apple.android.music.mediaapi.models.Playlist r8 = (com.apple.android.music.mediaapi.models.Playlist) r8
            java.lang.String r8 = r1.getChinSubtitle(r8)
            goto L1cf
        L1cb:
            java.lang.String r8 = r1.getPowerSwooshSubtitle(r5)
        L1cf:
            if (r0 == 0) goto L1d9
            r0 = r5
            com.apple.android.music.mediaapi.models.Playlist r0 = (com.apple.android.music.mediaapi.models.Playlist) r0
            java.lang.String r0 = r1.getChinDescription(r0)
            goto L1dd
        L1d9:
            java.lang.String r0 = r5.getDescription()
        L1dd:
            java.lang.String[] r27 = new java.lang.String[]{r8, r0}
            K.a0 r11 = new K.a0
            r13 = 8
            r11.<init>(r13)
            r29 = 0
            r30 = 0
            java.lang.String r28 = " "
            r32 = 30
            r31 = r11
            java.lang.String r11 = p042bi.n.b0(r27, r28, r29, r30, r31, r32)
            com.apple.android.music.mediaapi.models.internals.EditorialVideo$Flavor r13 = com.apple.android.music.mediaapi.models.internals.EditorialVideo.Flavor.SQUARE_1x1
            com.apple.android.music.mediaapi.models.internals.EditorialVideo r27 = r5.getEditorialVideo(r13)
            if (r57 == 0) goto L209
            if (r27 == 0) goto L209
            java.lang.String r28 = r27.getPreviewFrameImageUrl()
            r3 = r28
            r28 = r4
            goto L221
        L209:
            boolean r28 = r5.hasEditorialVideo(r13)
            if (r28 == 0) goto L21b
            com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor r3 = r13.getFallbackArt()
            r28 = r4
            r4 = 1
            java.lang.String r3 = r5.getEditorialArtworkImageUrl(r3, r4)
            goto L221
        L21b:
            r28 = r4
            java.lang.String r3 = r5.getImageUrl()
        L221:
            androidx.lifecycle.MutableLiveData r4 = new androidx.lifecycle.MutableLiveData
            r4.<init>()
            if (r3 == 0) goto L238
            java.lang.String[] r3 = new java.lang.String[]{r3}
            r4.setValue(r3)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            r30 = r0
            r31 = r6
            r29 = r11
            goto L28b
        L238:
            java.lang.Long r3 = r5.getPersistentId()
            if (r3 == 0) goto L283
            com.apple.android.music.listennow.ListenNowViewModel r3 = r1.mViewModel
            java.util.Map r3 = r3.getLocalMLArtworkURLCache()
            r29 = r11
            kotlin.Pair r11 = new kotlin.Pair
            int r30 = r5.getContentType()
            r31 = r6
            java.lang.Integer r6 = java.lang.Integer.valueOf(r30)
            r30 = r0
            java.lang.Long r0 = r5.getPersistentId()
            r11.<init>(r6, r0)
            java.lang.Object r0 = r3.get(r11)
            r33 = r0
            java.lang.String[] r33 = (java.lang.String[]) r33
            r5.getTitle()
            r5.getContentType()
            r5.getPersistentId()
            if (r33 == 0) goto L27b
            r36 = 0
            r37 = 0
            r34 = 0
            r35 = 0
            r38 = 63
            p042bi.n.b0(r33, r34, r35, r36, r37, r38)
        L27b:
            r0 = r33
            if (r0 == 0) goto L289
            r4.setValue(r0)
            goto L289
        L283:
            r30 = r0
            r31 = r6
            r29 = r11
        L289:
            kotlin.Unit r0 = kotlin.Unit.f62964a
        L28b:
            androidx.lifecycle.K r0 = r1.createMLArtworkObserver(r5)
            if (r57 == 0) goto L298
            if (r27 == 0) goto L298
            java.lang.String r3 = r27.getPreviewFrameArtworkBGColor()
            goto L2ac
        L298:
            boolean r3 = r5.hasEditorialVideo(r13)
            if (r3 == 0) goto L2a8
            com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor r3 = r13.getFallbackArt()
            r6 = 1
            java.lang.String r3 = r5.getEditorialArtworkBGColor(r3, r6)
            goto L2ac
        L2a8:
            java.lang.String r3 = r5.getArtworkBGColor()
        L2ac:
            com.apple.android.music.utils.F r6 = com.apple.android.music.utils.F.f51085a
            r6.getClass()
            if (r3 != 0) goto L2b8
            java.lang.String r6 = com.apple.android.music.utils.F.g(r26)
            goto L2b9
        L2b8:
            r6 = r3
        L2b9:
            java.lang.String r11 = "#"
            java.lang.String r13 = ""
            java.lang.String r11 = Gj.w.B(r6, r11, r13)
            int r13 = r11.length()
            r32 = r0
            r0 = 3
            r33 = r8
            if (r13 != r0) goto L30b
            java.util.ArrayList r13 = new java.util.ArrayList
            int r0 = r11.length()
            r13.<init>(r0)
            r0 = 0
        L2d6:
            int r8 = r11.length()
            if (r0 >= r8) goto L2f9
            char r8 = r11.charAt(r0)
            r34 = r0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r8)
            r0.append(r8)
            java.lang.String r0 = r0.toString()
            r13.add(r0)
            r23 = 1
            int r0 = r34 + 1
            goto L2d6
        L2f9:
            r37 = 0
            r39 = 62
            java.lang.String r35 = ""
            r36 = 0
            r38 = 0
            r34 = r13
            java.lang.String r11 = p042bi.v.j0(r34, r35, r36, r37, r38, r39)
            r8 = 6
            goto L324
        L30b:
            int r0 = r11.length()
            r8 = 6
            if (r0 <= r8) goto L324
            int r0 = r11.length()
            int r0 = r0 - r8
            int r13 = r11.length()
            java.lang.String r11 = r11.substring(r0, r13)
            java.lang.String r0 = "substring(...)"
            kotlin.jvm.internal.l.f(r11, r0)
        L324:
            Gj.C1149a.h(r22)
            r0 = r22
            int r11 = java.lang.Integer.parseInt(r11, r0)
            com.apple.android.music.utils.F$e r13 = new com.apple.android.music.utils.F$e
            int r0 = r11 >> 16
            r8 = 255(0xff, float:3.57E-43)
            r0 = r0 & r8
            r34 = r14
            r20 = 8
            int r14 = r11 >> 8
            r14 = r14 & r8
            r11 = r11 & r8
            r13.<init>(r0, r14, r11)
            float r0 = (float) r0
            r35 = 1132396544(0x437f0000, float:255.0)
            float r0 = r0 / r35
            float r14 = (float) r14
            float r14 = r14 / r35
            float r11 = (float) r11
            float r11 = r11 / r35
            r36 = 1025565713(0x3d20e411, float:0.03928)
            int r37 = (r0 > r36 ? 1 : (r0 == r36 ? 0 : -1))
            r8 = 1075419546(0x4019999a, float:2.4)
            r40 = 1029785518(0x3d6147ae, float:0.055)
            r41 = 1095678034(0x414eb852, float:12.92)
            if (r37 > 0) goto L36a
            float r37 = r0 / r41
            r43 = r3
            r42 = r4
            r45 = r9
            r44 = r15
            r3 = r37
            r37 = r0
            r0 = r14
            goto L388
        L36a:
            r37 = r0
            float r0 = r37 + r40
            r43 = r3
            r42 = r4
            double r3 = (double) r0
            r0 = r14
            r44 = r15
            double r14 = (double) r8
            double r3 = java.lang.Math.pow(r3, r14)
            float r3 = (float) r3
            r45 = r9
            r4 = 1065814589(0x3f870a3d, float:1.055)
            double r8 = (double) r4
            double r8 = java.lang.Math.pow(r8, r14)
            float r4 = (float) r8
            float r3 = r3 / r4
        L388:
            int r4 = (r0 > r36 ? 1 : (r0 == r36 ? 0 : -1))
            if (r4 > 0) goto L390
            float r14 = r0 / r41
            r9 = r3
            goto L3aa
        L390:
            float r14 = r0 + r40
            double r8 = (double) r14
            r4 = 1075419546(0x4019999a, float:2.4)
            double r14 = (double) r4
            double r8 = java.lang.Math.pow(r8, r14)
            float r4 = (float) r8
            r9 = r3
            r47 = r4
            r8 = 1065814589(0x3f870a3d, float:1.055)
            double r3 = (double) r8
            double r3 = java.lang.Math.pow(r3, r14)
            float r3 = (float) r3
            float r14 = r47 / r3
        L3aa:
            int r3 = (r11 > r36 ? 1 : (r11 == r36 ? 0 : -1))
            if (r3 > 0) goto L3b2
            float r3 = r11 / r41
            r15 = r9
            goto L3cc
        L3b2:
            float r3 = r11 + r40
            double r3 = (double) r3
            r15 = r9
            r8 = 1075419546(0x4019999a, float:2.4)
            double r8 = (double) r8
            double r3 = java.lang.Math.pow(r3, r8)
            float r3 = (float) r3
            r36 = r3
            r4 = 1065814589(0x3f870a3d, float:1.055)
            double r3 = (double) r4
            double r3 = java.lang.Math.pow(r3, r8)
            float r3 = (float) r3
            float r3 = r36 / r3
        L3cc:
            r4 = 1046066128(0x3e59b3d0, float:0.2126)
            float r4 = r4 * r15
            r8 = 1060575065(0x3f371759, float:0.7152)
            float r14 = r14 * r8
            float r14 = r14 + r4
            r4 = 1033100696(0x3d93dd98, float:0.0722)
            float r3 = r3 * r4
            float r3 = r3 + r14
            r4 = 1028443341(0x3d4ccccd, float:0.05)
            float r3 = r3 + r4
            r4 = 1065772646(0x3f866666, float:1.05)
            float r4 = r4 / r3
            I.J0 r3 = new I.J0
            r8 = 4
            r3.<init>(r8)
            java.lang.Float r8 = java.lang.Float.valueOf(r37)
            java.lang.Object r8 = r3.invoke(r8)
            java.lang.Number r8 = (java.lang.Number) r8
            float r8 = r8.floatValue()
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            java.lang.Object r0 = r3.invoke(r0)
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            java.lang.Float r9 = java.lang.Float.valueOf(r11)
            java.lang.Object r3 = r3.invoke(r9)
            java.lang.Number r3 = (java.lang.Number) r3
            float r3 = r3.floatValue()
            r9 = 1054027132(0x3ed32d7c, float:0.4124564)
            float r9 = r9 * r8
            r11 = 1052185655(0x3eb71437, float:0.3575761)
            float r11 = r11 * r0
            float r11 = r11 + r9
            r9 = 1043907740(0x3e38c49c, float:0.1804375)
            float r9 = r9 * r3
            float r9 = r9 + r11
            r11 = 1046071021(0x3e59c6ed, float:0.2126729)
            float r11 = r11 * r8
            r14 = 1060574263(0x3f371437, float:0.7151522)
            float r14 = r14 * r0
            float r14 = r14 + r11
            r11 = 1033097341(0x3d93d07d, float:0.072175)
            float r11 = r11 * r3
            float r11 = r11 + r14
            r14 = 1017012769(0x3c9e6221, float:0.0193339)
            float r8 = r8 * r14
            r14 = 1039407855(0x3df41aef, float:0.119192)
            float r0 = r0 * r14
            float r0 = r0 + r8
            r8 = 1064519457(0x3f734721, float:0.9503041)
            float r3 = r3 * r8
            float r3 = r3 + r0
            r0 = 1064522240(0x3f735200, float:0.95047)
            float r9 = r9 / r0
            r8 = 1065353216(0x3f800000, float:1.0)
            float r11 = r11 / r8
            r14 = 1066098376(0x3f8b5ec8, float:1.08883)
            float r3 = r3 / r14
            O4.x r15 = new O4.x
            r36 = r0
            r0 = 7
            r15.<init>(r0)
            java.lang.Float r0 = java.lang.Float.valueOf(r9)
            java.lang.Object r0 = r15.invoke(r0)
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            java.lang.Float r9 = java.lang.Float.valueOf(r11)
            java.lang.Object r9 = r15.invoke(r9)
            java.lang.Number r9 = (java.lang.Number) r9
            float r9 = r9.floatValue()
            java.lang.Float r3 = java.lang.Float.valueOf(r3)
            java.lang.Object r3 = r15.invoke(r3)
            java.lang.Number r3 = (java.lang.Number) r3
            float r3 = r3.floatValue()
            r11 = 116(0x74, float:1.63E-43)
            float r11 = (float) r11
            float r15 = r11 * r9
            r22 = r8
            r37 = r14
            r14 = 16
            float r8 = (float) r14
            float r15 = r15 - r8
            r14 = 500(0x1f4, float:7.0E-43)
            float r14 = (float) r14
            float r0 = r0 - r9
            float r0 = r0 * r14
            r40 = r3
            r41 = r4
            r3 = 200(0xc8, float:2.8E-43)
            float r4 = (float) r3
            float r9 = r9 - r40
            float r9 = r9 * r4
            float r3 = r0 * r0
            float r40 = r9 * r9
            float r3 = r40 + r3
            r40 = r4
            double r3 = (double) r3
            double r3 = java.lang.Math.sqrt(r3)
            float r3 = (float) r3
            r4 = r8
            double r8 = (double) r9
            r46 = r10
            r47 = r11
            double r10 = (double) r0
            double r8 = java.lang.Math.atan2(r8, r10)
            float r0 = (float) r8
            r8 = 1113927392(0x42652ee0, float:57.295776)
            float r0 = r0 * r8
            r8 = 0
            int r9 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
            if (r9 >= 0) goto L4bc
            r9 = 360(0x168, float:5.04E-43)
            float r9 = (float) r9
            float r0 = r0 + r9
        L4bc:
            com.apple.android.music.utils.F$c r9 = new com.apple.android.music.utils.F$c
            r9.<init>(r0, r3, r15)
            r10 = 3
            float r11 = (float) r10
            int r10 = (r41 > r11 ? 1 : (r41 == r11 ? 0 : -1))
            if (r10 < 0) goto L4d5
            com.apple.android.music.utils.F$a r0 = new com.apple.android.music.utils.F$a
            com.apple.android.music.utils.F$b r3 = new com.apple.android.music.utils.F$b
            r3.<init>(r6, r13, r9)
            r4 = 0
            r0.<init>(r3, r4)
            r15 = 4
            goto L72d
        L4d5:
            com.apple.android.music.utils.F$c r10 = new com.apple.android.music.utils.F$c
            r11 = 65
            float r11 = (float) r11
            float r15 = r11 / r15
            float r15 = r15 * r3
            r10.<init>(r0, r15, r11)
            r3 = 1078530011(0x40490fdb, float:3.1415927)
            float r0 = r0 * r3
            r3 = 180(0xb4, float:2.52E-43)
            float r3 = (float) r3
            float r0 = r0 / r3
            r41 = r9
            double r8 = (double) r0
            r0 = r4
            double r3 = java.lang.Math.cos(r8)
            float r3 = (float) r3
            float r3 = r3 * r15
            double r8 = java.lang.Math.sin(r8)
            float r4 = (float) r8
            float r15 = r15 * r4
            float r11 = r11 + r0
            float r11 = r11 / r47
            float r3 = r3 / r14
            float r3 = r3 + r11
            float r15 = r15 / r40
            float r0 = r11 - r15
            Cc.a r4 = new Cc.a
            r8 = 10
            r4.<init>(r8)
            java.lang.Float r3 = java.lang.Float.valueOf(r3)
            java.lang.Object r3 = r4.invoke(r3)
            java.lang.Number r3 = (java.lang.Number) r3
            float r3 = r3.floatValue()
            float r3 = r3 * r36
            java.lang.Float r8 = java.lang.Float.valueOf(r11)
            java.lang.Object r8 = r4.invoke(r8)
            java.lang.Number r8 = (java.lang.Number) r8
            float r8 = r8.floatValue()
            float r8 = r8 * r22
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            java.lang.Object r0 = r4.invoke(r0)
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            float r0 = r0 * r37
            com.apple.android.music.player2.A0 r4 = new com.apple.android.music.player2.A0
            r9 = 2
            r4.<init>(r9)
            r9 = 1078944666(0x404f639a, float:3.2404542)
            float r9 = r9 * r3
            r11 = -1077624588(0xffffffffbfc4c0f4, float:-1.5371385)
            float r11 = r11 * r8
            float r11 = r11 + r9
            r9 = -1090568318(0xffffffffbeff3f82, float:-0.4985314)
            float r9 = r9 * r0
            float r9 = r9 + r11
            java.lang.Float r9 = java.lang.Float.valueOf(r9)
            java.lang.Object r9 = r4.invoke(r9)
            java.lang.Number r9 = (java.lang.Number) r9
            float r9 = r9.floatValue()
            r11 = -1082646063(0xffffffffbf7821d1, float:-0.969266)
            float r11 = r11 * r3
            r14 = 1072701727(0x3ff0211f, float:1.8760108)
            float r14 = r14 * r8
            float r14 = r14 + r11
            r11 = 1026176672(0x3d2a36a0, float:0.041556)
            float r11 = r11 * r0
            float r11 = r11 + r14
            java.lang.Float r11 = java.lang.Float.valueOf(r11)
            java.lang.Object r11 = r4.invoke(r11)
            java.lang.Number r11 = (java.lang.Number) r11
            float r11 = r11.floatValue()
            r14 = 1029958229(0x3d63ea55, float:0.0556434)
            float r3 = r3 * r14
            r14 = -1101992918(0xffffffffbe50ec2a, float:-0.2040259)
            float r8 = r8 * r14
            float r8 = r8 + r3
            r3 = 1065833256(0x3f875328, float:1.0572252)
            float r0 = r0 * r3
            float r0 = r0 + r8
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            java.lang.Object r0 = r4.invoke(r0)
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            r3 = 0
            float r4 = java.lang.Math.max(r3, r9)
            r8 = r22
            float r4 = java.lang.Math.min(r4, r8)
            r9 = 255(0xff, float:3.57E-43)
            float r9 = (float) r9
            float r4 = r4 * r9
            int r4 = p347qi.a.b(r4)
            float r11 = java.lang.Math.max(r3, r11)
            float r11 = java.lang.Math.min(r11, r8)
            float r11 = r11 * r9
            int r11 = p347qi.a.b(r11)
            float r0 = java.lang.Math.max(r3, r0)
            float r0 = java.lang.Math.min(r0, r8)
            float r0 = r0 * r9
            int r0 = p347qi.a.b(r0)
            float r4 = (float) r4
            float r4 = r4 / r35
            float r8 = (float) r11
            float r8 = r8 / r35
            float r0 = (float) r0
            float r0 = r0 / r35
            float r11 = java.lang.Math.max(r8, r0)
            float r11 = java.lang.Math.max(r4, r11)
            float r14 = java.lang.Math.min(r8, r0)
            float r14 = java.lang.Math.min(r4, r14)
            float r15 = r11 + r14
            r22 = r0
            r3 = 2
            float r0 = (float) r3
            float r3 = r15 / r0
            int r35 = (r11 > r14 ? 1 : (r11 == r14 ? 0 : -1))
            r36 = 1114636288(0x42700000, float:60.0)
            if (r35 != 0) goto L5ea
            r4 = 0
            r14 = 0
            r15 = 4
            goto L61c
        L5ea:
            float r35 = r11 - r14
            r37 = 1056964608(0x3f000000, float:0.5)
            int r37 = (r3 > r37 ? 1 : (r3 == r37 ? 0 : -1))
            if (r37 <= 0) goto L5f5
            float r15 = r0 - r11
            float r15 = r15 - r14
        L5f5:
            float r14 = r35 / r15
            int r15 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r15 != 0) goto L60a
            float r4 = r8 - r22
            float r4 = r4 / r35
            int r8 = (r8 > r22 ? 1 : (r8 == r22 ? 0 : -1))
            if (r8 >= 0) goto L605
            r8 = 6
            goto L606
        L605:
            r8 = 0
        L606:
            float r8 = (float) r8
            float r4 = r4 + r8
        L608:
            r15 = 4
            goto L61a
        L60a:
            int r11 = (r11 > r8 ? 1 : (r11 == r8 ? 0 : -1))
            if (r11 != 0) goto L614
            float r4 = r22 - r4
            float r4 = r4 / r35
            float r4 = r4 + r0
            goto L608
        L614:
            float r4 = r4 - r8
            float r4 = r4 / r35
            r15 = 4
            float r8 = (float) r15
            float r4 = r4 + r8
        L61a:
            float r4 = r4 * r36
        L61c:
            r8 = 1120403456(0x42c80000, float:100.0)
            float r14 = r14 * r8
            float r3 = r3 * r8
            r11 = 1069547520(0x3fc00000, float:1.5)
            float r14 = r14 * r11
            float r11 = java.lang.Math.min(r14, r8)
            float r11 = r11 / r8
            float r3 = r3 / r8
            r8 = 1
            float r14 = (float) r8
            float r8 = r0 * r3
            float r8 = r8 - r14
            float r8 = java.lang.Math.abs(r8)
            float r8 = r14 - r8
            float r8 = r8 * r11
            r11 = 60
            float r11 = (float) r11
            float r11 = r4 / r11
            float r11 = r11 % r0
            float r11 = r11 - r14
            float r11 = java.lang.Math.abs(r11)
            float r14 = r14 - r11
            float r14 = r14 * r8
            float r0 = r8 / r0
            float r3 = r3 - r0
            int r0 = (r4 > r36 ? 1 : (r4 == r36 ? 0 : -1))
            if (r0 >= 0) goto L65e
            ai.u r0 = new ai.u
            java.lang.Float r4 = java.lang.Float.valueOf(r8)
            java.lang.Float r8 = java.lang.Float.valueOf(r14)
            r48 = 0
            java.lang.Float r11 = java.lang.Float.valueOf(r48)
            r0.<init>(r4, r8, r11)
            goto L6d1
        L65e:
            r48 = 0
            r0 = 1123024896(0x42f00000, float:120.0)
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 >= 0) goto L678
            ai.u r0 = new ai.u
            java.lang.Float r4 = java.lang.Float.valueOf(r14)
            java.lang.Float r8 = java.lang.Float.valueOf(r8)
            java.lang.Float r11 = java.lang.Float.valueOf(r48)
            r0.<init>(r4, r8, r11)
            goto L6d1
        L678:
            r0 = 1127481344(0x43340000, float:180.0)
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 >= 0) goto L690
            ai.u r0 = new ai.u
            java.lang.Float r4 = java.lang.Float.valueOf(r48)
            java.lang.Float r8 = java.lang.Float.valueOf(r8)
            java.lang.Float r11 = java.lang.Float.valueOf(r14)
            r0.<init>(r4, r8, r11)
            goto L6d1
        L690:
            r0 = 1131413504(0x43700000, float:240.0)
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 >= 0) goto L6a8
            ai.u r0 = new ai.u
            java.lang.Float r4 = java.lang.Float.valueOf(r48)
            java.lang.Float r11 = java.lang.Float.valueOf(r14)
            java.lang.Float r8 = java.lang.Float.valueOf(r8)
            r0.<init>(r4, r11, r8)
            goto L6d1
        L6a8:
            r0 = 1133903872(0x43960000, float:300.0)
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 >= 0) goto L6c0
            ai.u r0 = new ai.u
            java.lang.Float r4 = java.lang.Float.valueOf(r14)
            java.lang.Float r11 = java.lang.Float.valueOf(r48)
            java.lang.Float r8 = java.lang.Float.valueOf(r8)
            r0.<init>(r4, r11, r8)
            goto L6d1
        L6c0:
            ai.u r0 = new ai.u
            java.lang.Float r4 = java.lang.Float.valueOf(r8)
            java.lang.Float r8 = java.lang.Float.valueOf(r48)
            java.lang.Float r11 = java.lang.Float.valueOf(r14)
            r0.<init>(r4, r8, r11)
        L6d1:
            A r4 = r0.f29119a
            java.lang.Number r4 = (java.lang.Number) r4
            float r4 = r4.floatValue()
            B r8 = r0.f29120b
            java.lang.Number r8 = (java.lang.Number) r8
            float r8 = r8.floatValue()
            C r0 = r0.f29121c
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            com.apple.android.music.utils.F$e r11 = new com.apple.android.music.utils.F$e
            float r4 = r4 + r3
            float r4 = r4 * r9
            int r4 = p347qi.a.b(r4)
            float r8 = r8 + r3
            float r8 = r8 * r9
            int r8 = p347qi.a.b(r8)
            float r0 = r0 + r3
            float r0 = r0 * r9
            int r0 = p347qi.a.b(r0)
            r11.<init>(r4, r8, r0)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r4)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r8)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object[] r0 = new java.lang.Object[]{r3, r4, r0}
            r3 = 3
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r3)
            java.lang.String r3 = "#%02X%02X%02X"
            java.lang.String r0 = java.lang.String.format(r3, r0)
            com.apple.android.music.utils.F$a r3 = new com.apple.android.music.utils.F$a
            com.apple.android.music.utils.F$b r4 = new com.apple.android.music.utils.F$b
            r8 = r41
            r4.<init>(r6, r13, r8)
            com.apple.android.music.utils.F$b r6 = new com.apple.android.music.utils.F$b
            r6.<init>(r0, r11, r10)
            r3.<init>(r4, r6)
            r0 = r3
        L72d:
            com.apple.android.music.listennow.ListenNowEpoxyController$x r10 = new com.apple.android.music.listennow.ListenNowEpoxyController$x
            r10.<init>(r12, r1, r2, r5)
            java.lang.String r3 = r51.getId()
            java.lang.String r4 = r5.getId()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r8 = r45
            r6.<init>(r8)
            r6.append(r3)
            r9 = r46
            r6.append(r9)
            r6.append(r4)
            java.lang.String r3 = r6.toString()
            r10.p(r3)
            r10.t()
            r13 = r44
            r10.f38095b0 = r13
            java.lang.String r3 = r5.getExplanation()
            r10.t()
            r10.f38083H = r3
            com.apple.android.music.utils.F$b r3 = r0.f51087b
            if (r3 == 0) goto L76a
            java.lang.String r0 = r3.f51088a
            goto L76e
        L76a:
            com.apple.android.music.utils.F$b r0 = r0.f51086a
            java.lang.String r0 = r0.f51088a
        L76e:
            r10.t()
            r10.f38087T = r0
            r10.t()
            r3 = r43
            r10.f38088U = r3
            int r0 = r5.getContentType()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r10.t()
            r10.f38094a0 = r0
            r10.t()
            r6 = r42
            r10.f38084L = r6
            if (r57 == 0) goto L797
            if (r27 == 0) goto L797
            java.lang.String r0 = r27.getHlsVideoUrl()
            goto L798
        L797:
            r0 = 0
        L798:
            r10.t()
            r10.f38089V = r0
            java.lang.String r0 = com.apple.android.music.collection.mediaapi.viewmodel.UtilsKt.a(r5)
            r10.t()
            r10.f38085M = r0
            java.lang.String r0 = r5.getUniversalCloudLibraryId()
            if (r0 == 0) goto L7ae
            r0 = 1
            goto L7af
        L7ae:
            r0 = 0
        L7af:
            r10.t()
            r10.f38086Q = r0
            r10.t()
            r10.f38096c0 = r7
            r10.t()
            r14 = r34
            r10.f38097d0 = r14
            r10.t()
            r10.f38090W = r2
            r10.t()
            r0 = r33
            r10.f38091X = r0
            if (r30 == 0) goto L7d7
            r0 = r30
            r3 = 200(0xc8, float:2.8E-43)
            java.lang.String r0 = Gj.B.q0(r3, r0)
            goto L7d8
        L7d7:
            r0 = 0
        L7d8:
            r10.t()
            r10.f38092Y = r0
            boolean r0 = r5.isExplicit()
            r10.t()
            r10.f38093Z = r0
            r10.t()
            r2 = r31
            r10.f38098e0 = r2
            com.apple.android.music.listennow.ListenNowEpoxyController$y r0 = new com.apple.android.music.listennow.ListenNowEpoxyController$y
            r3 = r51
            r11 = r54
            r2 = r1
            r1 = r5
            r45 = r8
            r5 = r27
            r4 = r29
            r9 = r32
            r16 = 0
            r8 = r55
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r49 = r2
            r2 = r1
            r1 = r49
            r10.t()
            r10.f38099k = r0
            H6.b r0 = new H6.b
            r7 = 5
            r0.<init>(r9, r7, r6)
            r10.t()
            r10.l = r0
            com.apple.android.music.listennow.ListenNowEpoxyController$z r0 = new com.apple.android.music.listennow.ListenNowEpoxyController$z
            r0.<init>(r2, r3, r4, r1)
            r10.t()
            r10.f38101y = r0
            com.apple.android.music.listennow.ListenNowEpoxyController$A r0 = new com.apple.android.music.listennow.ListenNowEpoxyController$A
            r0.<init>(r1, r2, r3, r4, r5)
            r10.t()
            r10.f38100x = r0
            goto L84a
        L82e:
            r11 = r54
            r28 = r4
            r45 = r9
            r13 = r15
            r15 = 4
            r16 = 0
            r20 = 8
            boolean r0 = r5.isVideo()
            if (r0 == 0) goto L849
            r51.getTitle()
            r5.getType()
            r5.getId()
        L849:
            r10 = 0
        L84a:
            r12 = r10
            r10 = r24
            goto Lb01
        L84f:
            if (r8 == 0) goto L85a
            com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor r3 = r0.getFallbackArt()
            java.lang.String r3 = r8.getEditorialArtworkImageUrl(r3)
            goto L85b
        L85a:
            r3 = 0
        L85b:
            if (r8 == 0) goto L868
            com.apple.android.music.mediaapi.models.internals.EditorialVideo r4 = r8.getEditorialVideo(r0)
            if (r4 != 0) goto L864
            goto L868
        L864:
            r19 = r7
            r7 = r4
            goto L872
        L868:
            if (r3 != 0) goto L86f
            com.apple.android.music.mediaapi.models.internals.EditorialVideo r4 = r5.getEditorialVideo(r0)
            goto L864
        L86f:
            r19 = r7
            r7 = 0
        L872:
            if (r57 == 0) goto L87b
            if (r7 == 0) goto L87b
            java.lang.String r3 = r7.getPreviewFrameImageUrl()
            goto L885
        L87b:
            if (r3 != 0) goto L885
            com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor r3 = r0.getFallbackArt()
            java.lang.String r3 = r5.getEditorialArtworkImageUrl(r3, r10)
        L885:
            if (r57 == 0) goto L88e
            if (r7 == 0) goto L88e
            java.lang.String r4 = r7.getPreviewFrameArtworkBGColor()
            goto L8a2
        L88e:
            if (r8 == 0) goto L89a
            com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor r4 = r0.getFallbackArt()
            java.lang.String r4 = r8.getEditorialArtworkBGColor(r4)
            if (r4 != 0) goto L8a2
        L89a:
            com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor r4 = r0.getFallbackArt()
            java.lang.String r4 = r5.getEditorialArtworkBGColor(r4, r10)
        L8a2:
            if (r57 == 0) goto L8b1
            if (r7 == 0) goto L8b1
            java.lang.String[] r22 = r7.getPreviewFrameTextGradient()
            r54 = r0
            r31 = r2
            r15 = r22
            goto L8d1
        L8b1:
            if (r8 == 0) goto L8c3
            com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor r15 = r0.getFallbackArt()
            java.lang.String[] r15 = r8.getEditorialArtworkTextGradient(r15)
            if (r15 != 0) goto L8be
            goto L8c3
        L8be:
            r54 = r0
            r31 = r2
            goto L8d1
        L8c3:
            com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor r15 = r0.getFallbackArt()
            r54 = r0
            r31 = r2
            r0 = 0
            r2 = 2
            java.lang.String[] r15 = com.apple.android.music.mediaapi.models.MediaEntity.getEditorialArtworkTextGradient$default(r5, r15, r10, r2, r0)
        L8d1:
            if (r15 == 0) goto L8ee
            java.lang.Object r0 = p042bi.n.S(r15)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L8ee
            com.apple.android.music.utils.F r2 = com.apple.android.music.utils.F.f51085a
            r2.getClass()
            boolean r0 = com.apple.android.music.utils.F.h(r0)
            if (r0 == 0) goto L8e8
            r26 = -16777216(0xffffffffff000000, float:-1.7014118E38)
        L8e8:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r26)
            r15 = r0
            goto L8ef
        L8ee:
            r15 = 0
        L8ef:
            if (r57 == 0) goto L936
            if (r7 == 0) goto L936
            com.apple.android.music.mediaapi.models.internals.Gradient r0 = r7.getPreviewFrameArtworkGradient()
            if (r0 == 0) goto L92b
            java.lang.String r0 = r0.getColor()
            if (r0 != 0) goto L907
            if (r15 == 0) goto L906
            java.lang.String r0 = r7.getPreviewFrameArtworkBGColor()
            goto L907
        L906:
            r0 = 0
        L907:
            kotlin.Pair r2 = new kotlin.Pair
            if (r8 == 0) goto L910
            boolean r26 = r8.hasGradient()
            goto L91e
        L910:
            if (r0 == 0) goto L91c
            boolean r26 = Gj.A.Q(r0)
            if (r26 == 0) goto L919
            goto L91c
        L919:
            r26 = 1
            goto L91e
        L91c:
            r26 = r10
        L91e:
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r26)
            r2.<init>(r10, r0)
        L925:
            r18 = r12
            r10 = 0
        L928:
            r12 = 2
            goto L9a8
        L92b:
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r10 = 0
            r2.<init>(r0, r10)
            r18 = r12
            goto L928
        L936:
            if (r8 == 0) goto L962
            kotlin.Pair r2 = new kotlin.Pair
            boolean r0 = r8.hasGradient()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor r10 = r54.getFallbackArt()
            com.apple.android.music.mediaapi.models.internals.Gradient r10 = r8.getEditorialArtworkGradient(r10)
            if (r10 == 0) goto L952
            java.lang.String r10 = r10.getColor()
            if (r10 != 0) goto L95e
        L952:
            if (r15 == 0) goto L95d
            com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor r10 = r54.getFallbackArt()
            java.lang.String r10 = r8.getEditorialArtworkBGColor(r10)
            goto L95e
        L95d:
            r10 = 0
        L95e:
            r2.<init>(r0, r10)
            goto L925
        L962:
            com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor r0 = r54.getFallbackArt()
            r18 = r12
            r2 = 0
            r10 = 0
            r12 = 2
            com.apple.android.music.mediaapi.models.internals.Gradient r0 = com.apple.android.music.mediaapi.models.MediaEntity.getEditorialArtworkGradient$default(r5, r0, r10, r12, r2)
            if (r0 == 0) goto L9a0
            java.lang.String r0 = r0.getColor()
            if (r0 != 0) goto L983
            if (r15 == 0) goto L982
            com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor r0 = r54.getFallbackArt()
            java.lang.String r0 = com.apple.android.music.mediaapi.models.MediaEntity.getEditorialArtworkBGColor$default(r5, r0, r10, r12, r2)
            goto L983
        L982:
            r0 = 0
        L983:
            kotlin.Pair r2 = new kotlin.Pair
            if (r0 == 0) goto L992
            boolean r10 = Gj.A.Q(r0)
            if (r10 == 0) goto L98e
            goto L992
        L98e:
            r23 = 0
        L990:
            r10 = 1
            goto L995
        L992:
            r23 = 1
            goto L990
        L995:
            r26 = r23 ^ 1
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r26)
            r2.<init>(r10, r0)
            r10 = 0
            goto L9a8
        L9a0:
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r10 = 0
            r2.<init>(r0, r10)
        L9a8:
            java.lang.Object r0 = r2.component1()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            java.lang.Object r2 = r2.component2()
            java.lang.String r2 = (java.lang.String) r2
            boolean r10 = r5 instanceof com.apple.android.music.mediaapi.models.Playlist
            if (r10 == 0) goto L9c4
            r12 = r5
            com.apple.android.music.mediaapi.models.Playlist r12 = (com.apple.android.music.mediaapi.models.Playlist) r12
            java.lang.String r12 = r1.getChinTitle(r12)
            goto L9c8
        L9c4:
            java.lang.String r12 = r5.getTitle()
        L9c8:
            r54 = r0
            if (r10 == 0) goto L9d4
            r0 = r5
            com.apple.android.music.mediaapi.models.Playlist r0 = (com.apple.android.music.mediaapi.models.Playlist) r0
            java.lang.String r0 = r1.getChinSubtitle(r0)
            goto L9d8
        L9d4:
            java.lang.String r0 = r1.getPowerSwooshSubtitle(r5)
        L9d8:
            if (r10 == 0) goto L9e5
            r10 = r5
            com.apple.android.music.mediaapi.models.Playlist r10 = (com.apple.android.music.mediaapi.models.Playlist) r10
            java.lang.String r10 = r1.getChinDescription(r10)
        L9e1:
            r29 = r4
            r4 = r0
            goto L9ea
        L9e5:
            java.lang.String r10 = r5.getDescription()
            goto L9e1
        L9ea:
            com.apple.android.music.listennow.ListenNowEpoxyController$B r0 = new com.apple.android.music.listennow.ListenNowEpoxyController$B
            r34 = r12
            r12 = r54
            r54 = r7
            r7 = r3
            r3 = r34
            r34 = r14
            r14 = r2
            r2 = r1
            r1 = r18
            r18 = r8
            r8 = r29
            r0.<init>(r1, r2, r3, r4, r5)
            r1 = r5
            r5 = r3
            java.lang.String r2 = r51.getId()
            java.lang.String r3 = r1.getId()
            r29 = r11
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>(r6)
            r11.append(r2)
            r11.append(r9)
            r11.append(r3)
            java.lang.String r2 = r11.toString()
            r0.p(r2)
            r0.t()
            r0.f38117Y = r13
            java.lang.String r2 = r1.getExplanation()
            if (r2 != 0) goto La36
            if (r18 == 0) goto La35
            java.lang.String r2 = r18.getExplanation()
            goto La36
        La35:
            r2 = 0
        La36:
            r0.t()
            r0.f38126y = r2
            r0.t()
            r0.f38109L = r8
            int r2 = r1.getContentType()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0.t()
            r0.f38116X = r2
            r0.t()
            r0.f38108H = r7
            q8.W2 r2 = androidx.databinding.g.f30585b
            if (r2 == 0) goto La57
            goto La58
        La57:
            r2 = 0
        La58:
            if (r2 == 0) goto La64
            r8 = 1
            int r2 = p338q8.W2.O(r1, r8)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            goto La65
        La64:
            r2 = 0
        La65:
            r0.t()
            r0.f38121c0 = r2
            if (r57 == 0) goto La73
            if (r54 == 0) goto La73
            java.lang.String r2 = r54.getHlsVideoUrl()
            goto La74
        La73:
            r2 = 0
        La74:
            r0.t()
            r0.f38110M = r2
            r0.t()
            r0.f38111Q = r5
            r0.t()
            r0.f38112T = r4
            if (r10 == 0) goto La8c
            r3 = 200(0xc8, float:2.8E-43)
            java.lang.String r2 = Gj.B.q0(r3, r10)
            goto La8d
        La8c:
            r2 = 0
        La8d:
            r0.t()
            r0.f38113U = r2
            boolean r2 = r1.isExplicit()
            r0.t()
            r0.f38114V = r2
            r0.t()
            r0.f38115W = r15
            r0.t()
            r0.f38118Z = r12
            r0.t()
            r0.f38119a0 = r14
            r0.t()
            r2 = r29
            r0.f38120b0 = r2
            r0.t()
            r14 = r34
            r0.f38122d0 = r14
            r0.t()
            r2 = r31
            r0.f38123e0 = r2
            r2 = r0
            com.apple.android.music.listennow.ListenNowEpoxyController$C r0 = new com.apple.android.music.listennow.ListenNowEpoxyController$C
            r3 = r51
            r7 = r54
            r9 = r55
            r12 = r2
            r45 = r6
            r8 = r16
            r11 = r19
            r10 = r24
            r2 = r50
            r6 = r4
            r4 = r18
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r12.t()
            r12.f38124k = r0
            com.apple.android.music.listennow.ListenNowEpoxyController$D r0 = new com.apple.android.music.listennow.ListenNowEpoxyController$D
            r2 = r51
            r3 = r4
            r4 = r5
            r5 = r6
            r6 = r50
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r6 = r5
            r5 = r4
            r4 = r3
            r12.t()
            r12.f38125x = r0
            com.apple.android.music.listennow.ListenNowEpoxyController$E r0 = new com.apple.android.music.listennow.ListenNowEpoxyController$E
            r3 = r51
            r2 = r1
            r1 = r50
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r12.t()
            r12.l = r0
        Lb01:
            if (r12 == 0) goto Lb06
            r11.add(r12)
        Lb06:
            r23 = 1
            int r4 = r28 + 1
            r3 = r51
            r8 = r10
            r0 = r11
            r15 = r13
            r7 = r21
            r14 = r23
            r2 = r25
            r9 = r45
            goto L123
        Lb19:
            r11 = r0
            r10 = r8
            r10.F(r11)
            r1.add(r10)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r17
        Lb24:
            r10 = 0
            return r10
    }

    private static final java.lang.CharSequence buildPowerSwoosh$lambda$40$lambda$37$lambda$36$lambda$32(java.lang.String r1) {
            if (r1 == 0) goto La
            int r0 = r1.length()
            if (r0 != 0) goto L9
            goto La
        L9:
            return r1
        La:
            java.lang.String r1 = ""
            return r1
    }

    private static final void buildPowerSwoosh$lambda$40$lambda$37$lambda$36$lambda$35(androidx.lifecycle.K r0, androidx.lifecycle.MutableLiveData r1, com.apple.android.music.M0 r2, com.airbnb.epoxy.AbstractC3235l.a r3) {
            if (r0 == 0) goto L5
            r1.removeObserver(r0)
        L5:
            return
    }

    private final void buildRecommendedFriendsSwoosh(com.apple.android.music.mediaapi.models.Recommendation r18, int r19, com.apple.android.music.common.S0 r20) {
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = r20
            com.apple.android.music.listennow.ListenNowEpoxyController$G r3 = new com.apple.android.music.listennow.ListenNowEpoxyController$G
            r3.<init>(r0, r1)
            r2.l(r3)
            r3 = 0
            r4 = 0
            r5 = 12
            r6 = 0
            N8.c$b r4 = addSectionHeader$default(r0, r1, r2, r3, r4, r5, r6)
            r6 = r2
            java.util.Map r1 = r18.getRelationships()
            if (r1 == 0) goto L171
            java.lang.String r2 = "contents"
            java.lang.Object r1 = r1.get(r2)
            com.apple.android.music.mediaapi.models.internals.Relationship r1 = (com.apple.android.music.mediaapi.models.internals.Relationship) r1
            if (r1 == 0) goto L171
            com.apple.android.music.mediaapi.models.MediaEntity[] r7 = r1.getEntities()
            if (r7 == 0) goto L171
            com.apple.android.music.listennow.ListenNowEpoxyController$M r8 = new com.apple.android.music.listennow.ListenNowEpoxyController$M
            r8.<init>(r0)
            java.lang.String r1 = r18.getId()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r9 = "recommendation:"
            r2.<init>(r9)
            r2.append(r1)
            java.lang.String r1 = ":carousel"
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            r8.p(r1)
            int r1 = r0.STANDARD_SWOOSH_ITEMS_ON_SCREEN
            float r1 = (float) r1
            r8.G(r1)
            int r1 = r0.peek
            r8.L(r1)
            com.airbnb.epoxy.Carousel$b r10 = new com.airbnb.epoxy.Carousel$b
            int r11 = r0.endSpacing
            android.content.Context r1 = r0.mCtx
            android.content.res.Resources r1 = r1.getResources()
            r2 = 2131166668(0x7f0705cc, float:1.7947588E38)
            int r12 = r1.getDimensionPixelSize(r2)
            int r13 = r0.endSpacing
            android.content.Context r1 = r0.mCtx
            android.content.res.Resources r1 = r1.getResources()
            r2 = 2131165701(0x7f070205, float:1.7945627E38)
            int r14 = r1.getDimensionPixelSize(r2)
            int r15 = r0.itemSpacing
            r10.<init>(r11, r12, r13, r14, r15)
            r8.K(r10)
            java.lang.String r1 = r18.getId()
            r8.E(r1)
            c8.c r1 = r0.mEpoxyVisRegistry
            java.lang.String r2 = "registry"
            kotlin.jvm.internal.l.g(r1, r2)
            c8.b r5 = new c8.b
            r5.<init>(r1)
            r1 = 20
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r5.f37431k = r1
            com.apple.android.music.listennow.ListenNowEpoxyController$H r0 = new com.apple.android.music.listennow.ListenNowEpoxyController$H
            r1 = r17
            r2 = r18
            r3 = r19
            r0.<init>(r1, r2, r3, r4, r5)
            r16 = r2
            r2 = r0
            r0 = r1
            r1 = r16
            r8.H(r2)
            com.apple.android.music.listennow.ListenNowEpoxyController$I r2 = new com.apple.android.music.listennow.ListenNowEpoxyController$I
            r2.<init>(r5)
            r8.I(r2)
            com.apple.android.music.listennow.ListenNowEpoxyController$J r2 = new com.apple.android.music.listennow.ListenNowEpoxyController$J
            r2.<init>(r0, r1, r3, r4)
            r8.J(r2)
            r1.getId()
            r1.getTitle()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            int r3 = r7.length
            r4 = 0
        Lcc:
            if (r4 >= r3) goto L16b
            r5 = r7[r4]
            java.util.Set r10 = r0.getMRemovedRecommendedFriendIds()
            java.lang.Iterable r10 = (java.lang.Iterable) r10
            java.lang.String r11 = r5.getId()
            boolean r10 = p042bi.v.T(r10, r11)
            r11 = 0
            if (r10 != 0) goto L162
            com.apple.android.music.mediaapi.models.internals.Attributes r10 = r5.getAttributes()
            if (r10 == 0) goto L162
            com.apple.android.music.B1 r11 = new com.apple.android.music.B1
            r11.<init>()
            java.lang.String r10 = r1.getId()
            java.lang.String r12 = r5.getId()
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>(r9)
            r13.append(r10)
            java.lang.String r10 = ":relationship:"
            r13.append(r10)
            r13.append(r12)
            java.lang.String r10 = r13.toString()
            r11.p(r10)
            java.lang.String r10 = r5.getArtworkBGColor()
            r11.t()
            r11.f37909y = r10
            int r10 = r5.getContentType()
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            r11.t()
            r11.f37905Q = r10
            java.lang.String r10 = r5.getImageUrl()
            r11.t()
            r11.f37908x = r10
            java.lang.String r10 = r5.getTitle()
            r11.t()
            r11.f37902H = r10
            java.lang.String r10 = r5.getSubtitle()
            r11.t()
            r11.f37903L = r10
            com.apple.android.music.model.SocialProfileStatus r10 = r5.getSocialProfileFollowStatus()
            r11.t()
            r11.f37906T = r10
            java.lang.String r10 = r5.getAction()
            r11.t()
            r11.f37904M = r10
            com.apple.android.music.listennow.ListenNowEpoxyController$K r10 = new com.apple.android.music.listennow.ListenNowEpoxyController$K
            r10.<init>(r5, r1, r0, r6)
            r11.t()
            r11.f37907k = r10
            com.apple.android.music.listennow.ListenNowEpoxyController$L r10 = new com.apple.android.music.listennow.ListenNowEpoxyController$L
            r10.<init>(r5, r0, r1)
            r11.t()
            r11.l = r10
        L162:
            if (r11 == 0) goto L167
            r2.add(r11)
        L167:
            int r4 = r4 + 1
            goto Lcc
        L16b:
            r8.F(r2)
            r0.add(r8)
        L171:
            return
    }

    private final boolean buildStandardSwoosh(com.apple.android.music.mediaapi.models.Recommendation r8, java.util.Map<java.lang.String, ? extends java.util.List<com.apple.android.music.utils.C4175t0<java.lang.String, com.apple.android.music.mediaapi.models.SocialProfile>>> r9, int r10, com.apple.android.music.common.S0 r11, boolean r12, p200j8.B r13) {
            r7 = this;
            com.apple.android.music.mediaapi.models.internals.Attributes r2 = r8.getAttributes()
            r3 = 0
            if (r2 == 0) goto Lc
            java.lang.String r2 = r2.getKind()
            goto Ld
        Lc:
            r2 = r3
        Ld:
            java.lang.String r5 = "concerts-for-you"
            boolean r2 = kotlin.jvm.internal.l.c(r2, r5)
            if (r2 == 0) goto L53
            java.util.Map r2 = r8.getRelationships()
            if (r2 == 0) goto L29
            java.lang.String r5 = "contents"
            java.lang.Object r2 = r2.get(r5)
            com.apple.android.music.mediaapi.models.internals.Relationship r2 = (com.apple.android.music.mediaapi.models.internals.Relationship) r2
            if (r2 == 0) goto L29
            com.apple.android.music.mediaapi.models.MediaEntity[] r3 = r2.getEntities()
        L29:
            r2 = 1
            r5 = 0
            if (r3 == 0) goto L33
            int r3 = r3.length
            if (r3 != 0) goto L31
            goto L33
        L31:
            r3 = r5
            goto L34
        L33:
            r3 = r2
        L34:
            if (r13 == 0) goto L37
            goto L38
        L37:
            r2 = r5
        L38:
            if (r3 != 0) goto L52
            boolean r3 = p200j8.w.c()
            if (r3 == 0) goto L52
            if (r2 == 0) goto L52
            com.apple.android.music.listennow.i r6 = new com.apple.android.music.listennow.i
            r6.<init>(r7, r8, r11)
            r0 = r7
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            boolean r0 = r0.buildStandardSwoosh(r1, r2, r3, r4, r5, r6)
            return r0
        L52:
            return r5
        L53:
            com.apple.android.music.listennow.j r6 = new com.apple.android.music.listennow.j
            r6.<init>(r7, r8, r11)
            r0 = r7
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            boolean r0 = r0.buildStandardSwoosh(r1, r2, r3, r4, r5, r6)
            return r0
    }

    private final boolean buildStandardSwoosh(com.apple.android.music.mediaapi.models.Recommendation r17, java.util.Map<java.lang.String, ? extends java.util.List<com.apple.android.music.utils.C4175t0<java.lang.String, com.apple.android.music.mediaapi.models.SocialProfile>>> r18, int r19, com.apple.android.music.common.S0 r20, boolean r21, p308oi.p<? super com.apple.android.music.mediaapi.models.MediaEntity, ? super java.util.List<p020ai.u<java.lang.String, java.lang.String, java.lang.String>>, ? extends com.airbnb.epoxy.AbstractC3235l> r22) {
            r16 = this;
            r3 = 0
            r4 = 0
            r5 = 12
            r6 = 0
            r0 = r16
            r1 = r17
            r2 = r20
            N8.c$b r4 = addSectionHeader$default(r0, r1, r2, r3, r4, r5, r6)
            java.util.Map r1 = r17.getRelationships()
            r6 = 0
            if (r1 == 0) goto Lf9
            java.lang.String r2 = "contents"
            java.lang.Object r1 = r1.get(r2)
            com.apple.android.music.mediaapi.models.internals.Relationship r1 = (com.apple.android.music.mediaapi.models.internals.Relationship) r1
            if (r1 == 0) goto Lf9
            com.apple.android.music.mediaapi.models.MediaEntity[] r7 = r1.getEntities()
            if (r7 == 0) goto Lf9
            com.apple.android.music.listennow.ListenNowEpoxyController$W r8 = new com.apple.android.music.listennow.ListenNowEpoxyController$W
            r8.<init>(r0)
            java.lang.String r1 = r17.getId()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "recommendation:"
            r2.<init>(r3)
            r2.append(r1)
            java.lang.String r1 = ":carousel"
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            r8.p(r1)
            int r1 = r0.STANDARD_SWOOSH_ITEMS_ON_SCREEN
            float r1 = (float) r1
            r8.G(r1)
            int r1 = r0.peek
            r8.L(r1)
            com.airbnb.epoxy.Carousel$b r9 = new com.airbnb.epoxy.Carousel$b
            int r10 = r0.endSpacing
            android.content.Context r1 = r0.mCtx
            android.content.res.Resources r1 = r1.getResources()
            r2 = 2131166668(0x7f0705cc, float:1.7947588E38)
            int r11 = r1.getDimensionPixelSize(r2)
            int r12 = r0.endSpacing
            android.content.Context r1 = r0.mCtx
            android.content.res.Resources r1 = r1.getResources()
            r2 = 2131165701(0x7f070205, float:1.7945627E38)
            int r13 = r1.getDimensionPixelSize(r2)
            int r14 = r0.itemSpacing
            r9.<init>(r10, r11, r12, r13, r14)
            r8.K(r9)
            java.lang.String r1 = r17.getId()
            r8.E(r1)
            c8.c r1 = r0.mEpoxyVisRegistry
            java.lang.String r2 = "registry"
            kotlin.jvm.internal.l.g(r1, r2)
            c8.b r5 = new c8.b
            r5.<init>(r1)
            r1 = 20
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r5.f37431k = r1
            com.apple.android.music.listennow.ListenNowEpoxyController$T r0 = new com.apple.android.music.listennow.ListenNowEpoxyController$T
            r1 = r16
            r2 = r17
            r3 = r19
            r0.<init>(r1, r2, r3, r4, r5)
            r15 = r1
            r1 = r0
            r0 = r15
            r8.H(r1)
            com.apple.android.music.listennow.ListenNowEpoxyController$U r1 = new com.apple.android.music.listennow.ListenNowEpoxyController$U
            r1.<init>(r5)
            r8.I(r1)
            com.apple.android.music.listennow.ListenNowEpoxyController$V r1 = new com.apple.android.music.listennow.ListenNowEpoxyController$V
            r1.<init>(r0, r2, r3, r4)
            r8.J(r1)
            r2.getId()
            r2.getTitle()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            int r2 = r7.length
            r3 = r6
        Lc1:
            if (r6 >= r2) goto Lf2
            r4 = r7[r6]
            Xa.b r5 = r0.mSocialBadging
            r9 = r18
            java.util.List r5 = r5.b(r4, r9)
            boolean r10 = C9.G.j(r4)
            r11 = 0
            if (r10 == 0) goto Ldb
            if (r21 == 0) goto Ld7
            goto Ldb
        Ld7:
            r3 = 1
        Ld8:
            r10 = r22
            goto Lea
        Ldb:
            com.apple.android.music.mediaapi.models.internals.Attributes r10 = r4.getAttributes()
            if (r10 == 0) goto Ld8
            r10 = r22
            java.lang.Object r4 = r10.invoke(r4, r5)
            r11 = r4
            com.airbnb.epoxy.l r11 = (com.airbnb.epoxy.AbstractC3235l) r11
        Lea:
            if (r11 == 0) goto Lef
            r1.add(r11)
        Lef:
            int r6 = r6 + 1
            goto Lc1
        Lf2:
            r8.F(r1)
            r0.add(r8)
            return r3
        Lf9:
            return r6
    }

    private static final com.airbnb.epoxy.AbstractC3235l buildStandardSwoosh$lambda$41(com.apple.android.music.listennow.ListenNowEpoxyController r16, com.apple.android.music.mediaapi.models.Recommendation r17, com.apple.android.music.common.S0 r18, com.apple.android.music.mediaapi.models.MediaEntity r19, java.util.List r20) {
            r0 = r16
            r1 = r17
            r2 = r19
            java.lang.String r3 = "entity"
            kotlin.jvm.internal.l.g(r2, r3)
            boolean r3 = r2 instanceof com.apple.android.music.mediaapi.models.Concert
            r4 = 0
            if (r3 == 0) goto L14
            r3 = r2
            com.apple.android.music.mediaapi.models.Concert r3 = (com.apple.android.music.mediaapi.models.Concert) r3
            goto L15
        L14:
            r3 = r4
        L15:
            if (r3 == 0) goto L1c
            com.apple.android.music.mediaapi.models.MediaEntity r5 = r3.getArtist()
            goto L1d
        L1c:
            r5 = r4
        L1d:
            if (r5 == 0) goto L24
            java.lang.String r6 = r5.getImageUrl()
            goto L25
        L24:
            r6 = r4
        L25:
            if (r3 == 0) goto L2c
            java.time.LocalDateTime r7 = r3.getStartLocalDateTime()
            goto L2d
        L2c:
            r7 = r4
        L2d:
            if (r7 == 0) goto L40
            java.time.Month r8 = r7.getMonth()
            if (r8 == 0) goto L40
            java.time.format.TextStyle r9 = java.time.format.TextStyle.SHORT_STANDALONE
            java.util.Locale r10 = java.util.Locale.getDefault()
            java.lang.String r8 = r8.getDisplayName(r9, r10)
            goto L41
        L40:
            r8 = r4
        L41:
            java.util.Locale r9 = java.util.Locale.getDefault()
            java.text.NumberFormat r9 = java.text.NumberFormat.getInstance(r9)
            if (r7 == 0) goto L58
            int r7 = r7.getDayOfMonth()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            java.lang.String r7 = r9.format(r7)
            goto L59
        L58:
            r7 = r4
        L59:
            if (r3 == 0) goto L66
            com.apple.android.music.mediaapi.models.MediaEntity r9 = r3.getVenue()
            if (r9 == 0) goto L66
            java.lang.String r9 = r9.getTitle()
            goto L67
        L66:
            r9 = r4
        L67:
            android.content.Context r10 = r0.mCtx
            r11 = 0
            java.lang.String r10 = com.apple.android.music.collection.mediaapi.controller.b.c.b(r10, r3, r11)
            r2.getTitle()
            if (r5 == 0) goto L76
            r5.getArtworkBGColor()
        L76:
            com.apple.android.music.y1 r11 = new com.apple.android.music.y1
            r11.<init>()
            java.lang.String r12 = r1.getId()
            java.lang.String r13 = r2.getId()
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            java.lang.String r15 = "recommendation:"
            r14.<init>(r15)
            r14.append(r12)
            java.lang.String r12 = ":relationship:"
            r14.append(r12)
            r14.append(r13)
            java.lang.String r12 = r14.toString()
            r11.p(r12)
            if (r5 == 0) goto La3
            java.lang.String r12 = r5.getArtworkBGColor()
            goto La4
        La3:
            r12 = r4
        La4:
            r11.t()
            r11.f51701H = r12
            int r12 = r2.getContentType()
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            r11.t()
            r11.f51707V = r12
            r11.t()
            r11.f51715y = r6
            float r6 = r2.getImageAspectRatio()
            r11.t()
            r11.f51708W = r6
            r6 = 2131232645(0x7f080785, float:1.8081405E38)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r11.t()
            r11.f51702L = r6
            if (r5 == 0) goto Ldb
            java.lang.String r5 = r5.getTitle()
            if (r5 != 0) goto Ld9
            goto Ldb
        Ld9:
            r4 = r5
            goto Le1
        Ldb:
            if (r3 == 0) goto Le1
            java.lang.String r4 = r3.getTitle()
        Le1:
            r11.t()
            r11.f51704Q = r4
            r11.t()
            r11.f51712a0 = r7
            r11.t()
            r11.f51711Z = r8
            r11.t()
            r11.f51705T = r9
            r11.t()
            r11.f51706U = r10
            com.apple.android.music.listennow.ListenNowEpoxyController$N r3 = new com.apple.android.music.listennow.ListenNowEpoxyController$N
            r4 = r18
            r3.<init>(r2, r1, r0, r4)
            r11.t()
            r11.f51713k = r3
            com.apple.android.music.listennow.ListenNowEpoxyController$O r3 = new com.apple.android.music.listennow.ListenNowEpoxyController$O
            r3.<init>(r0)
            r11.t()
            r11.l = r3
            com.apple.android.music.listennow.ListenNowEpoxyController$P r3 = new com.apple.android.music.listennow.ListenNowEpoxyController$P
            r3.<init>(r2, r0, r1)
            r11.t()
            r11.f51714x = r3
            return r11
    }

    private static final com.airbnb.epoxy.AbstractC3235l buildStandardSwoosh$lambda$44(com.apple.android.music.listennow.ListenNowEpoxyController r11, com.apple.android.music.mediaapi.models.Recommendation r12, com.apple.android.music.common.S0 r13, com.apple.android.music.mediaapi.models.MediaEntity r14, java.util.List r15) {
            java.lang.String r0 = "entity"
            kotlin.jvm.internal.l.g(r14, r0)
            androidx.lifecycle.MutableLiveData r4 = new androidx.lifecycle.MutableLiveData
            r4.<init>()
            java.lang.String r0 = r14.getImageUrl()
            if (r0 == 0) goto L18
            java.lang.String[] r0 = new java.lang.String[]{r0}
            r4.setValue(r0)
            goto L55
        L18:
            java.lang.Long r0 = r14.getPersistentId()
            if (r0 == 0) goto L55
            com.apple.android.music.listennow.ListenNowViewModel r0 = r11.mViewModel
            java.util.Map r0 = r0.getLocalMLArtworkURLCache()
            kotlin.Pair r2 = new kotlin.Pair
            int r3 = r14.getContentType()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Long r5 = r14.getPersistentId()
            r2.<init>(r3, r5)
            java.lang.Object r0 = r0.get(r2)
            r5 = r0
            java.lang.String[] r5 = (java.lang.String[]) r5
            r14.getTitle()
            r14.getContentType()
            r14.getPersistentId()
            if (r5 == 0) goto L50
            r8 = 0
            r9 = 0
            r6 = 0
            r7 = 0
            r10 = 63
            p042bi.n.b0(r5, r6, r7, r8, r9, r10)
        L50:
            if (r5 == 0) goto L55
            r4.setValue(r5)
        L55:
            int r0 = r14.getContentType()
            r2 = 9
            if (r0 != r2) goto L67
            android.content.Context r0 = r11.mCtx
            r2 = 2132019290(0x7f14085a, float:1.967691E38)
            java.lang.String r0 = r0.getString(r2)
            goto L6b
        L67:
            java.lang.String r0 = r14.getSubtitle()
        L6b:
            androidx.lifecycle.K r6 = r11.createMLArtworkObserver(r14)
            r14.getTitle()
            r14.isFavorite()
            r14.isExplicit()
            com.apple.android.music.w1 r7 = new com.apple.android.music.w1
            r7.<init>()
            java.lang.String r2 = r12.getId()
            java.lang.String r3 = r14.getId()
            int r5 = r11.getInstanceCount(r12, r14)
            java.lang.String r8 = "recommendation:"
            java.lang.String r9 = ":relationship:"
            java.lang.String r10 = ":"
            java.lang.StringBuilder r2 = A6.m.b(r8, r2, r9, r3, r10)
            r2.append(r5)
            java.lang.String r2 = r2.toString()
            r7.p(r2)
            java.lang.String r2 = r14.getArtworkBGColor()
            r7.t()
            r7.f51559M = r2
            int r2 = r14.getContentType()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r7.t()
            r7.f51564W = r2
            r7.t()
            r7.f51571y = r4
            float r2 = r14.getImageAspectRatio()
            r7.t()
            r7.f51565X = r2
            q8.W2 r2 = r11.mBindingComp
            r3 = 0
            r5 = 0
            com.apple.android.music.model.CollectionItemView r3 = r14.toCollectionItemView(r3, r5)
            int r2 = r2.b(r3)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r7.t()
            r7.f51560Q = r2
            java.lang.String r2 = com.apple.android.music.collection.mediaapi.viewmodel.UtilsKt.a(r14)
            r7.t()
            r7.f51557H = r2
            java.lang.String r2 = r14.getUniversalCloudLibraryId()
            if (r2 == 0) goto Le6
            r5 = 1
        Le6:
            r7.t()
            r7.f51558L = r5
            java.lang.String r2 = r14.getTitle()
            r7.t()
            r7.f51562U = r2
            boolean r2 = r14.isExplicit()
            r7.t()
            r7.f51567Z = r2
            boolean r2 = com.apple.android.music.collection.mediaapi.controller.b.c.g(r14)
            r7.t()
            r7.f51566Y = r2
            r7.t()
            r7.f51563V = r0
            r7.t()
            r7.f51568a0 = r15
            com.apple.android.music.listennow.ListenNowEpoxyController$Q r0 = new com.apple.android.music.listennow.ListenNowEpoxyController$Q
            r3 = r11
            r2 = r12
            r5 = r13
            r1 = r14
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7.t()
            r7.f51569k = r0
            com.apple.android.music.listennow.ListenNowEpoxyController$R r13 = new com.apple.android.music.listennow.ListenNowEpoxyController$R
            r13.<init>(r6, r4, r11)
            r7.t()
            r7.l = r13
            com.apple.android.music.listennow.ListenNowEpoxyController$S r13 = new com.apple.android.music.listennow.ListenNowEpoxyController$S
            r13.<init>(r14, r11, r12)
            r7.t()
            r7.f51570x = r13
            return r7
    }

    private final void buildSuperHero(com.apple.android.music.mediaapi.models.Recommendation r19, java.util.Map<java.lang.String, ? extends java.util.List<com.apple.android.music.utils.C4175t0<java.lang.String, com.apple.android.music.mediaapi.models.SocialProfile>>> r20, java.util.Map<java.lang.String, com.apple.android.music.mediaapi.models.internals.InflectionPoints> r21, int r22, com.apple.android.music.common.S0 r23, boolean r24) {
            r18 = this;
            java.util.Map r0 = r19.getRelationships()
            if (r0 == 0) goto L16c
            java.lang.String r1 = "contents"
            java.lang.Object r0 = r0.get(r1)
            com.apple.android.music.mediaapi.models.internals.Relationship r0 = (com.apple.android.music.mediaapi.models.internals.Relationship) r0
            if (r0 == 0) goto L16c
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = r0.getEntities()
            if (r0 == 0) goto L16c
            r19.getId()
            r19.getTitle()
            java.lang.Object r0 = p042bi.n.S(r0)
            r7 = r0
            com.apple.android.music.mediaapi.models.MediaEntity r7 = (com.apple.android.music.mediaapi.models.MediaEntity) r7
            if (r7 == 0) goto L16c
            com.apple.android.music.mediaapi.models.internals.EditorialCard r8 = r7.getEditorialCard()
            if (r8 == 0) goto L16c
            java.lang.String r0 = r8.getExplanation()
            if (r0 != 0) goto L35
            java.lang.String r0 = r19.getTitle()
        L35:
            r3 = r0
            r6 = 0
            r4 = 0
            r5 = 8
            r0 = r18
            r1 = r19
            r2 = r23
            addSectionHeader$default(r0, r1, r2, r3, r4, r5, r6)
            android.content.Context r1 = r0.mCtx
            android.content.res.Resources r1 = r1.getResources()
            r2 = 2131034135(0x7f050017, float:1.767878E38)
            boolean r1 = r1.getBoolean(r2)
            if (r1 == 0) goto L56
            com.apple.android.music.mediaapi.models.internals.EditorialVideo$Flavor r1 = com.apple.android.music.mediaapi.models.internals.EditorialVideo.Flavor.TALL_3x4
        L54:
            r9 = r1
            goto L59
        L56:
            com.apple.android.music.mediaapi.models.internals.EditorialVideo$Flavor r1 = com.apple.android.music.mediaapi.models.internals.EditorialVideo.Flavor.WIDE_21x9
            goto L54
        L59:
            com.apple.android.music.mediaapi.models.internals.EditorialVideo r10 = r8.getEditorialVideo(r9)
            r1 = 1
            if (r24 == 0) goto L68
            if (r10 == 0) goto L68
            java.lang.String r2 = r10.getPreviewFrameImageUrl()
        L66:
            r11 = r2
            goto L7b
        L68:
            com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor r2 = r9.getFallbackArt()
            java.lang.String r2 = r8.getEditorialArtworkImageUrl(r2)
            if (r2 != 0) goto L66
            com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor r2 = r9.getFallbackArt()
            java.lang.String r2 = r7.getEditorialArtworkImageUrl(r2, r1)
            goto L66
        L7b:
            if (r24 == 0) goto L85
            if (r10 == 0) goto L85
            java.lang.String r1 = r10.getPreviewFrameArtworkBGColor()
        L83:
            r12 = r1
            goto L99
        L85:
            com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor r2 = r9.getFallbackArt()
            java.lang.String r2 = r8.getEditorialArtworkBGColor(r2)
            if (r2 != 0) goto L98
            com.apple.android.music.mediaapi.models.internals.Artwork$EditorialFlavor r2 = r9.getFallbackArt()
            java.lang.String r1 = r7.getEditorialArtworkBGColor(r2, r1)
            goto L83
        L98:
            r12 = r2
        L99:
            Xa.b r1 = r0.mSocialBadging
            r2 = r20
            java.util.List r13 = r1.b(r7, r2)
            r1 = r21
            kotlin.Pair r1 = r0.checkForLiveEvent(r7, r1)
            java.lang.Object r2 = r1.getFirst()
            r14 = r2
            java.lang.Boolean r14 = (java.lang.Boolean) r14
            boolean r15 = r14.booleanValue()
            java.lang.Object r1 = r1.getSecond()
            java.lang.String r1 = (java.lang.String) r1
            r2 = r1
            kotlin.jvm.internal.F r1 = new kotlin.jvm.internal.F
            r1.<init>()
            com.apple.android.music.listennow.ListenNowEpoxyController$Z r0 = new com.apple.android.music.listennow.ListenNowEpoxyController$Z
            r5 = r1
            r6 = r8
            r4 = r7
            r7 = r1
            r3 = r8
            r8 = r4
            r16 = r9
            r9 = r2
            r2 = r18
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            java.lang.String r1 = r19.getId()
            java.lang.String r2 = r4.getId()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "recommendation:"
            r5.<init>(r6)
            r5.append(r1)
            java.lang.String r1 = ":relationship:"
            r5.append(r1)
            r5.append(r2)
            java.lang.String r1 = r5.toString()
            r0.p(r1)
            r0.t()
            r0.f47994y = r12
            int r1 = r4.getContentType()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.t()
            r0.f47987M = r1
            r0.t()
            r0.f47993x = r11
            r1 = 0
            if (r24 == 0) goto L10f
            if (r10 == 0) goto L10f
            java.lang.String r1 = r10.getHlsVideoUrl()
        L10f:
            r0.t()
            r0.f47985H = r1
            java.lang.String r1 = r3.getCaption()
            r0.t()
            r0.f47986L = r1
            boolean r1 = r3.hasGradient()
            r0.t()
            r0.f47988Q = r1
            r0.t()
            r0.f47989T = r14
            r0.t()
            r0.f47990U = r9
            r0.t()
            r0.f47991V = r13
            r1 = r0
            com.apple.android.music.listennow.ListenNowEpoxyController$X r0 = new com.apple.android.music.listennow.ListenNowEpoxyController$X
            r6 = r18
            r2 = r22
            r9 = r23
            r5 = r10
            r8 = r15
            r7 = r16
            r10 = r1
            r1 = r4
            r4 = r3
            r3 = r19
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r3 = r4
            r4 = r1
            r10.t()
            r10.f47992k = r0
            com.apple.android.music.listennow.ListenNowEpoxyController$Y r0 = new com.apple.android.music.listennow.ListenNowEpoxyController$Y
            r1 = r18
            r2 = r4
            r6 = r5
            r4 = r22
            r5 = r3
            r3 = r19
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r17 = r1
            r1 = r0
            r0 = r17
            r10.t()
            r10.l = r1
            r0.add(r10)
        L16c:
            return
    }

    public static /* synthetic */ kotlin.Unit c(Y7.d r0, android.view.View r1) {
            kotlin.Unit r0 = prepareVideoForCard$lambda$131$lambda$128(r0, r1)
            return r0
    }

    private final boolean cardNeedsVideoPreparation(java.lang.String r4, java.lang.String r5, android.view.TextureView r6, java.lang.String r7) {
            r3 = this;
            r0 = 0
            if (r4 == 0) goto L41
            if (r5 != 0) goto L41
            android.view.TextureView$SurfaceTextureListener r5 = r6.getSurfaceTextureListener()
            boolean r1 = r5 instanceof Y7.d
            r2 = 1
            if (r1 == 0) goto L38
            Y7.d r5 = (Y7.d) r5
            java.lang.String r1 = r5.f26792a
            boolean r1 = r4.equals(r1)
            if (r1 == 0) goto L21
            com.apple.android.music.listennow.ListenNowEpoxyController$a0 r5 = new com.apple.android.music.listennow.ListenNowEpoxyController$a0
            r5.<init>(r7, r4, r3)
            r6.addOnLayoutChangeListener(r5)
            return r0
        L21:
            android.graphics.SurfaceTexture r0 = r6.getSurfaceTexture()
            if (r0 == 0) goto L2a
            r5.onSurfaceTextureDestroyed(r0)
        L2a:
            com.apple.android.music.figarometrics.events.ComponentRenderEvent r5 = r5.f26794c
            r3.cleanupVideoForCard(r6, r5)
            com.apple.android.music.listennow.ListenNowEpoxyController$c0 r5 = new com.apple.android.music.listennow.ListenNowEpoxyController$c0
            r5.<init>(r6, r7, r4, r3)
            p468x2.ViewTreeObserverOnPreDrawListenerC6775t.a(r6, r5)
            return r2
        L38:
            com.apple.android.music.listennow.ListenNowEpoxyController$b0 r0 = new com.apple.android.music.listennow.ListenNowEpoxyController$b0
            r0.<init>(r5, r7, r4, r3)
            r6.addOnLayoutChangeListener(r0)
            return r2
        L41:
            return r0
    }

    private final kotlin.Pair<java.lang.Boolean, java.lang.String> checkForLiveEvent(com.apple.android.music.mediaapi.models.MediaEntity r14, java.util.Map<java.lang.String, com.apple.android.music.mediaapi.models.internals.InflectionPoints> r15) {
            r13 = this;
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r14.getAttributes()
            r1 = 0
            r2 = 0
            if (r0 == 0) goto L89
            com.apple.android.music.mediaapi.models.internals.AirTime r0 = r0.getAirTime()
            if (r0 == 0) goto L89
            com.apple.android.music.mediaapi.models.internals.Attributes r3 = r14.getAttributes()
            if (r3 == 0) goto L1f
            java.lang.Boolean r3 = r3.getSupportsAirTimeUpdates()
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
            goto L20
        L1f:
            r3 = r2
        L20:
            if (r3 == 0) goto L7b
            if (r15 == 0) goto L56
            java.lang.String r3 = r14.getId()
            java.lang.Object r15 = r15.get(r3)
            com.apple.android.music.mediaapi.models.internals.InflectionPoints r15 = (com.apple.android.music.mediaapi.models.internals.InflectionPoints) r15
            if (r15 == 0) goto L56
            boolean r0 = r13.mInflectionPtRefreshRequested
            if (r0 == 0) goto L52
            boolean r0 = r15.isDirty(r2)
            if (r0 == 0) goto L52
            java.lang.String r0 = r14.getId()
            if (r0 == 0) goto L46
            java.util.Set<java.lang.String> r3 = r13.mInflectionPtsLookupIds
            r3.add(r0)
            goto L8a
        L46:
            r14.toString()
            java.lang.Throwable r0 = new java.lang.Throwable
            r0.<init>()
            r0.fillInStackTrace()
            goto L8a
        L52:
            r14.getId()
            goto L8a
        L56:
            java.lang.String r15 = r14.getId()
            if (r15 == 0) goto L62
            java.util.Set<java.lang.String> r3 = r13.mInflectionPtsLookupIds
            r3.add(r15)
            goto L6d
        L62:
            r14.toString()
            java.lang.Throwable r15 = new java.lang.Throwable
            r15.<init>()
            r15.fillInStackTrace()
        L6d:
            com.apple.android.music.mediaapi.models.internals.InflectionPoints r15 = new com.apple.android.music.mediaapi.models.internals.InflectionPoints
            java.lang.String r3 = r0.getStart()
            java.lang.String r0 = r0.getEnd()
            r15.<init>(r3, r0, r1)
            goto L8a
        L7b:
            com.apple.android.music.mediaapi.models.internals.InflectionPoints r15 = new com.apple.android.music.mediaapi.models.internals.InflectionPoints
            java.lang.String r3 = r0.getStart()
            java.lang.String r0 = r0.getEnd()
            r15.<init>(r3, r0, r1)
            goto L8a
        L89:
            r15 = r1
        L8a:
            if (r15 == 0) goto L16e
            java.util.Date r0 = r15.getStartTime()     // Catch: java.lang.Exception -> L15e
            java.util.Date r3 = r15.getEndTime()     // Catch: java.lang.Exception -> L15e
            java.util.Date r4 = new java.util.Date     // Catch: java.lang.Exception -> L15e
            r4.<init>()     // Catch: java.lang.Exception -> L15e
            boolean r5 = r15.isLive()     // Catch: java.lang.Exception -> L15e
            r6 = 1
            if (r5 == 0) goto Lc9
            java.lang.String r14 = r14.getId()     // Catch: java.lang.Exception -> Lc3
            if (r14 == 0) goto Lc6
            java.util.TreeSet<ai.u<java.lang.String, com.apple.android.music.listennow.ListenNowEpoxyController$d, java.util.Date>> r0 = r13.mUpcomingLiveEvents     // Catch: java.lang.Exception -> Lc3
            ai.u r2 = new ai.u     // Catch: java.lang.Exception -> Lc3
            com.apple.android.music.listennow.ListenNowEpoxyController$d r4 = com.apple.android.music.listennow.ListenNowEpoxyController.EnumC3728d.END     // Catch: java.lang.Exception -> Lc3
            r2.<init>(r14, r4, r3)     // Catch: java.lang.Exception -> Lc3
            r0.add(r2)     // Catch: java.lang.Exception -> Lc3
            java.util.TreeSet<ai.u<java.lang.String, com.apple.android.music.listennow.ListenNowEpoxyController$d, java.util.Date>> r14 = r13.mUpcomingLiveEvents     // Catch: java.lang.Exception -> Lc3
            r14.size()     // Catch: java.lang.Exception -> Lc3
            java.util.TreeSet<ai.u<java.lang.String, com.apple.android.music.listennow.ListenNowEpoxyController$d, java.util.Date>> r7 = r13.mUpcomingLiveEvents     // Catch: java.lang.Exception -> Lc3
            r12 = 63
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            p042bi.v.j0(r7, r8, r9, r10, r11, r12)     // Catch: java.lang.Exception -> Lc3
            goto Lc6
        Lc3:
            r2 = r6
            goto L15e
        Lc6:
            r2 = r6
            goto L164
        Lc9:
            boolean r5 = r15.isUpcoming()     // Catch: java.lang.Exception -> L15e
            if (r5 == 0) goto L147
            long r7 = r0.getTime()     // Catch: java.lang.Exception -> L15e
            long r4 = r4.getTime()     // Catch: java.lang.Exception -> L15e
            long r7 = r7 - r4
            java.util.concurrent.TimeUnit r4 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: java.lang.Exception -> L15e
            long r4 = r4.toDays(r7)     // Catch: java.lang.Exception -> L15e
            r7 = 0
            int r7 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r7 != 0) goto Le7
            com.apple.android.music.utils.J$a r4 = com.apple.android.music.utils.J.a.SHORT_TIME     // Catch: java.lang.Exception -> L15e
            goto L110
        Le7:
            r7 = 1
            int r7 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            r8 = 8
            if (r7 > 0) goto Lf5
            int r7 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
            if (r7 >= 0) goto Lf5
            r7 = r6
            goto Lf6
        Lf5:
            r7 = r2
        Lf6:
            if (r7 == 0) goto Lfb
            com.apple.android.music.utils.J$a r4 = com.apple.android.music.utils.J.a.SHORT_DAY_AND_TIME     // Catch: java.lang.Exception -> L15e
            goto L110
        Lfb:
            int r7 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r7 > 0) goto L109
            r7 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            int r4 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r4 > 0) goto L109
            goto L10a
        L109:
            r6 = r2
        L10a:
            if (r6 == 0) goto L10f
            com.apple.android.music.utils.J$a r4 = com.apple.android.music.utils.J.a.MONTH_AND_DAY     // Catch: java.lang.Exception -> L15e
            goto L110
        L10f:
            r4 = r1
        L110:
            if (r4 == 0) goto L118
            android.content.Context r5 = r13.mCtx     // Catch: java.lang.Exception -> L15e
            java.lang.String r1 = com.apple.android.music.utils.J.s(r5, r0, r4, r1)     // Catch: java.lang.Exception -> L15e
        L118:
            java.lang.String r14 = r14.getId()     // Catch: java.lang.Exception -> L15e
            if (r14 == 0) goto L164
            java.util.TreeSet<ai.u<java.lang.String, com.apple.android.music.listennow.ListenNowEpoxyController$d, java.util.Date>> r4 = r13.mUpcomingLiveEvents     // Catch: java.lang.Exception -> L15e
            ai.u r5 = new ai.u     // Catch: java.lang.Exception -> L15e
            com.apple.android.music.listennow.ListenNowEpoxyController$d r6 = com.apple.android.music.listennow.ListenNowEpoxyController.EnumC3728d.START     // Catch: java.lang.Exception -> L15e
            r5.<init>(r14, r6, r0)     // Catch: java.lang.Exception -> L15e
            r4.add(r5)     // Catch: java.lang.Exception -> L15e
            java.util.TreeSet<ai.u<java.lang.String, com.apple.android.music.listennow.ListenNowEpoxyController$d, java.util.Date>> r0 = r13.mUpcomingLiveEvents     // Catch: java.lang.Exception -> L15e
            ai.u r4 = new ai.u     // Catch: java.lang.Exception -> L15e
            com.apple.android.music.listennow.ListenNowEpoxyController$d r5 = com.apple.android.music.listennow.ListenNowEpoxyController.EnumC3728d.END     // Catch: java.lang.Exception -> L15e
            r4.<init>(r14, r5, r3)     // Catch: java.lang.Exception -> L15e
            r0.add(r4)     // Catch: java.lang.Exception -> L15e
            java.util.TreeSet<ai.u<java.lang.String, com.apple.android.music.listennow.ListenNowEpoxyController$d, java.util.Date>> r14 = r13.mUpcomingLiveEvents     // Catch: java.lang.Exception -> L15e
            r14.size()     // Catch: java.lang.Exception -> L15e
            java.util.TreeSet<ai.u<java.lang.String, com.apple.android.music.listennow.ListenNowEpoxyController$d, java.util.Date>> r3 = r13.mUpcomingLiveEvents     // Catch: java.lang.Exception -> L15e
            r8 = 63
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            p042bi.v.j0(r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Exception -> L15e
            goto L164
        L147:
            r14.getId()     // Catch: java.lang.Exception -> L15e
            java.util.TreeSet<ai.u<java.lang.String, com.apple.android.music.listennow.ListenNowEpoxyController$d, java.util.Date>> r14 = r13.mUpcomingLiveEvents     // Catch: java.lang.Exception -> L15e
            r14.size()     // Catch: java.lang.Exception -> L15e
            java.util.TreeSet<ai.u<java.lang.String, com.apple.android.music.listennow.ListenNowEpoxyController$d, java.util.Date>> r3 = r13.mUpcomingLiveEvents     // Catch: java.lang.Exception -> L15e
            r8 = 63
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            p042bi.v.j0(r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Exception -> L15e
            r15.invalidate()     // Catch: java.lang.Exception -> L15e
            goto L164
        L15e:
            r15.getStart()
            r15.getEnd()
        L164:
            kotlin.Pair r13 = new kotlin.Pair
            java.lang.Boolean r14 = java.lang.Boolean.valueOf(r2)
            r13.<init>(r14, r1)
            return r13
        L16e:
            kotlin.Pair r13 = new kotlin.Pair
            java.lang.Boolean r14 = java.lang.Boolean.FALSE
            r13.<init>(r14, r1)
            return r13
    }

    private final <T extends com.airbnb.epoxy.AbstractC3245w<?>, S extends androidx.databinding.ViewDataBinding> void checkToAnimateLiveBadging(T r5, T r6, S r7) {
            r4 = this;
            boolean r0 = r5 instanceof com.apple.android.music.M0
            java.lang.String r1 = "upcomingTime(...)"
            java.lang.String r2 = "liveBadge"
            java.lang.String r3 = "upcomingText"
            if (r0 == 0) goto Lcd
            boolean r0 = r6 instanceof com.apple.android.music.M0
            if (r0 == 0) goto Lcd
            boolean r0 = r7 instanceof p338q8.AbstractC6233zb
            if (r0 == 0) goto Lcd
            com.apple.android.music.M0 r6 = (com.apple.android.music.M0) r6
            java.lang.String r0 = r6.f38097d0
            if (r0 == 0) goto L40
            int r0 = r0.length()
            if (r0 <= 0) goto L40
            r0 = r5
            com.apple.android.music.M0 r0 = (com.apple.android.music.M0) r0
            boolean r0 = r0.f38096c0
            if (r0 == 0) goto L40
            q8.zb r7 = (p338q8.AbstractC6233zb) r7
            q8.D3 r5 = r7.f74066h0
            com.apple.android.music.common.views.CustomTextView r5 = r5.f69756X
            java.lang.String r6 = r6.f38097d0
            r5.setText(r6)
            android.view.View r5 = r7.f74062d0
            kotlin.jvm.internal.l.f(r5, r2)
            q8.D3 r6 = r7.f74066h0
            com.apple.android.music.common.views.CustomTextView r6 = r6.f69756X
            kotlin.jvm.internal.l.f(r6, r3)
            access$animateLiveBadgingTransition(r4, r5, r6)
            return
        L40:
            boolean r0 = r6.f38096c0
            if (r0 == 0) goto L63
            r0 = r5
            com.apple.android.music.M0 r0 = (com.apple.android.music.M0) r0
            java.lang.String r0 = r0.f38097d0
            if (r0 == 0) goto L63
            int r0 = r0.length()
            if (r0 <= 0) goto L63
            q8.zb r7 = (p338q8.AbstractC6233zb) r7
            q8.D3 r5 = r7.f74066h0
            com.apple.android.music.common.views.CustomTextView r5 = r5.f69756X
            kotlin.jvm.internal.l.f(r5, r3)
            android.view.View r6 = r7.f74062d0
            kotlin.jvm.internal.l.f(r6, r2)
            access$animateLiveBadgingTransition(r4, r5, r6)
            return
        L63:
            boolean r0 = r6.f38096c0
            if (r0 == 0) goto L79
            r0 = r5
            com.apple.android.music.M0 r0 = (com.apple.android.music.M0) r0
            boolean r0 = r0.f38096c0
            if (r0 != 0) goto L79
            q8.zb r7 = (p338q8.AbstractC6233zb) r7
            android.view.View r5 = r7.f74062d0
            kotlin.jvm.internal.l.f(r5, r2)
            access$animateLiveBadgingExpiration(r4, r5)
            return
        L79:
            java.lang.String r0 = r6.f38097d0
            if (r0 == 0) goto La6
            int r0 = r0.length()
            if (r0 <= 0) goto La6
            r0 = r5
            com.apple.android.music.M0 r0 = (com.apple.android.music.M0) r0
            java.lang.String r0 = r0.f38097d0
            if (r0 == 0) goto L90
            int r0 = r0.length()
            if (r0 != 0) goto La6
        L90:
            q8.zb r7 = (p338q8.AbstractC6233zb) r7
            q8.D3 r5 = r7.f74066h0
            com.apple.android.music.common.views.CustomTextView r5 = r5.f69756X
            java.lang.String r6 = r6.f38097d0
            r5.setText(r6)
            q8.D3 r5 = r7.f74066h0
            com.apple.android.music.common.views.CustomTextView r5 = r5.f69756X
            kotlin.jvm.internal.l.f(r5, r3)
            access$animateLiveBadgingExpiration(r4, r5)
            return
        La6:
            java.lang.String r0 = r6.f38097d0
            if (r0 == 0) goto L27a
            com.apple.android.music.M0 r5 = (com.apple.android.music.M0) r5
            java.lang.String r2 = r5.f38097d0
            if (r2 == 0) goto L27a
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L27a
            q8.zb r7 = (p338q8.AbstractC6233zb) r7
            q8.D3 r7 = r7.f74066h0
            com.apple.android.music.common.views.CustomTextView r7 = r7.f69756X
            kotlin.jvm.internal.l.f(r7, r3)
            java.lang.String r6 = r6.f38097d0
            kotlin.jvm.internal.l.f(r6, r1)
            java.lang.String r5 = r5.f38097d0
            kotlin.jvm.internal.l.f(r5, r1)
            access$animateLiveBadgingUpdate(r4, r7, r6, r5)
            return
        Lcd:
            boolean r0 = r5 instanceof com.apple.android.music.N0
            if (r0 == 0) goto L1a4
            boolean r0 = r6 instanceof com.apple.android.music.N0
            if (r0 == 0) goto L1a4
            boolean r0 = r7 instanceof p338q8.Bb
            if (r0 == 0) goto L1a4
            com.apple.android.music.N0 r6 = (com.apple.android.music.N0) r6
            java.lang.String r0 = r6.f38122d0
            if (r0 == 0) goto L10b
            int r0 = r0.length()
            if (r0 <= 0) goto L10b
            r0 = r5
            com.apple.android.music.N0 r0 = (com.apple.android.music.N0) r0
            java.lang.Boolean r0 = r0.f38120b0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L10b
            q8.Bb r7 = (p338q8.Bb) r7
            q8.D3 r5 = r7.f69642k0
            com.apple.android.music.common.views.CustomTextView r5 = r5.f69756X
            java.lang.String r6 = r6.f38122d0
            r5.setText(r6)
            android.view.View r5 = r7.f69638g0
            kotlin.jvm.internal.l.f(r5, r2)
            q8.D3 r6 = r7.f69642k0
            com.apple.android.music.common.views.CustomTextView r6 = r6.f69756X
            kotlin.jvm.internal.l.f(r6, r3)
            access$animateLiveBadgingTransition(r4, r5, r6)
            return
        L10b:
            java.lang.Boolean r0 = r6.f38120b0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L132
            r0 = r5
            com.apple.android.music.N0 r0 = (com.apple.android.music.N0) r0
            java.lang.String r0 = r0.f38122d0
            if (r0 == 0) goto L132
            int r0 = r0.length()
            if (r0 <= 0) goto L132
            q8.Bb r7 = (p338q8.Bb) r7
            q8.D3 r5 = r7.f69642k0
            com.apple.android.music.common.views.CustomTextView r5 = r5.f69756X
            kotlin.jvm.internal.l.f(r5, r3)
            android.view.View r6 = r7.f69638g0
            kotlin.jvm.internal.l.f(r6, r2)
            access$animateLiveBadgingTransition(r4, r5, r6)
            return
        L132:
            java.lang.Boolean r0 = r6.f38120b0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L150
            r0 = r5
            com.apple.android.music.N0 r0 = (com.apple.android.music.N0) r0
            java.lang.Boolean r0 = r0.f38120b0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L150
            q8.Bb r7 = (p338q8.Bb) r7
            android.view.View r5 = r7.f69638g0
            kotlin.jvm.internal.l.f(r5, r2)
            access$animateLiveBadgingExpiration(r4, r5)
            return
        L150:
            java.lang.String r0 = r6.f38122d0
            if (r0 == 0) goto L17d
            int r0 = r0.length()
            if (r0 <= 0) goto L17d
            r0 = r5
            com.apple.android.music.N0 r0 = (com.apple.android.music.N0) r0
            java.lang.String r0 = r0.f38122d0
            if (r0 == 0) goto L167
            int r0 = r0.length()
            if (r0 != 0) goto L17d
        L167:
            q8.Bb r7 = (p338q8.Bb) r7
            q8.D3 r5 = r7.f69642k0
            com.apple.android.music.common.views.CustomTextView r5 = r5.f69756X
            java.lang.String r6 = r6.f38122d0
            r5.setText(r6)
            q8.D3 r5 = r7.f69642k0
            com.apple.android.music.common.views.CustomTextView r5 = r5.f69756X
            kotlin.jvm.internal.l.f(r5, r3)
            access$animateLiveBadgingExpiration(r4, r5)
            return
        L17d:
            java.lang.String r0 = r6.f38122d0
            if (r0 == 0) goto L27a
            com.apple.android.music.N0 r5 = (com.apple.android.music.N0) r5
            java.lang.String r2 = r5.f38122d0
            if (r2 == 0) goto L27a
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L27a
            q8.Bb r7 = (p338q8.Bb) r7
            q8.D3 r7 = r7.f69642k0
            com.apple.android.music.common.views.CustomTextView r7 = r7.f69756X
            kotlin.jvm.internal.l.f(r7, r3)
            java.lang.String r6 = r6.f38122d0
            kotlin.jvm.internal.l.f(r6, r1)
            java.lang.String r5 = r5.f38122d0
            kotlin.jvm.internal.l.f(r5, r1)
            access$animateLiveBadgingUpdate(r4, r7, r6, r5)
            return
        L1a4:
            boolean r0 = r5 instanceof com.apple.android.music.r1
            if (r0 == 0) goto L27b
            boolean r0 = r6 instanceof com.apple.android.music.r1
            if (r0 == 0) goto L27b
            boolean r0 = r7 instanceof p338q8.AbstractC6100re
            if (r0 == 0) goto L27b
            com.apple.android.music.r1 r6 = (com.apple.android.music.r1) r6
            java.lang.String r0 = r6.f47990U
            if (r0 == 0) goto L1e2
            int r0 = r0.length()
            if (r0 <= 0) goto L1e2
            r0 = r5
            com.apple.android.music.r1 r0 = (com.apple.android.music.r1) r0
            java.lang.Boolean r0 = r0.f47989T
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L1e2
            q8.re r7 = (p338q8.AbstractC6100re) r7
            q8.D3 r5 = r7.f73397d0
            com.apple.android.music.common.views.CustomTextView r5 = r5.f69756X
            java.lang.String r6 = r6.f47990U
            r5.setText(r6)
            android.view.View r5 = r7.f73394a0
            kotlin.jvm.internal.l.f(r5, r2)
            q8.D3 r6 = r7.f73397d0
            com.apple.android.music.common.views.CustomTextView r6 = r6.f69756X
            kotlin.jvm.internal.l.f(r6, r3)
            access$animateLiveBadgingTransition(r4, r5, r6)
            return
        L1e2:
            java.lang.Boolean r0 = r6.f47989T
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L209
            r0 = r5
            com.apple.android.music.r1 r0 = (com.apple.android.music.r1) r0
            java.lang.String r0 = r0.f47990U
            if (r0 == 0) goto L209
            int r0 = r0.length()
            if (r0 <= 0) goto L209
            q8.re r7 = (p338q8.AbstractC6100re) r7
            q8.D3 r5 = r7.f73397d0
            com.apple.android.music.common.views.CustomTextView r5 = r5.f69756X
            kotlin.jvm.internal.l.f(r5, r3)
            android.view.View r6 = r7.f73394a0
            kotlin.jvm.internal.l.f(r6, r2)
            access$animateLiveBadgingTransition(r4, r5, r6)
            return
        L209:
            java.lang.Boolean r0 = r6.f47989T
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L227
            r0 = r5
            com.apple.android.music.r1 r0 = (com.apple.android.music.r1) r0
            java.lang.Boolean r0 = r0.f47989T
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L227
            q8.re r7 = (p338q8.AbstractC6100re) r7
            android.view.View r5 = r7.f73394a0
            kotlin.jvm.internal.l.f(r5, r2)
            access$animateLiveBadgingExpiration(r4, r5)
            return
        L227:
            java.lang.String r0 = r6.f47990U
            if (r0 == 0) goto L254
            int r0 = r0.length()
            if (r0 <= 0) goto L254
            r0 = r5
            com.apple.android.music.r1 r0 = (com.apple.android.music.r1) r0
            java.lang.String r0 = r0.f47990U
            if (r0 == 0) goto L23e
            int r0 = r0.length()
            if (r0 != 0) goto L254
        L23e:
            q8.re r7 = (p338q8.AbstractC6100re) r7
            q8.D3 r5 = r7.f73397d0
            com.apple.android.music.common.views.CustomTextView r5 = r5.f69756X
            java.lang.String r6 = r6.f47990U
            r5.setText(r6)
            q8.D3 r5 = r7.f73397d0
            com.apple.android.music.common.views.CustomTextView r5 = r5.f69756X
            kotlin.jvm.internal.l.f(r5, r3)
            access$animateLiveBadgingExpiration(r4, r5)
            return
        L254:
            java.lang.String r0 = r6.f47990U
            if (r0 == 0) goto L27a
            com.apple.android.music.r1 r5 = (com.apple.android.music.r1) r5
            java.lang.String r2 = r5.f47990U
            if (r2 == 0) goto L27a
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L27a
            q8.re r7 = (p338q8.AbstractC6100re) r7
            q8.D3 r7 = r7.f73397d0
            com.apple.android.music.common.views.CustomTextView r7 = r7.f69756X
            kotlin.jvm.internal.l.f(r7, r3)
            java.lang.String r6 = r6.f47990U
            kotlin.jvm.internal.l.f(r6, r1)
            java.lang.String r5 = r5.f47990U
            kotlin.jvm.internal.l.f(r5, r1)
            access$animateLiveBadgingUpdate(r4, r7, r6, r5)
        L27a:
            return
        L27b:
            access$getTAG$cp()
            java.lang.Class r4 = r5.getClass()
            kotlin.jvm.internal.H r5 = kotlin.jvm.internal.G.f62970a
            vi.d r4 = r5.b(r4)
            r4.i()
            java.lang.Class r4 = r6.getClass()
            vi.d r4 = r5.b(r4)
            r4.i()
            java.lang.Class r4 = r7.getClass()
            vi.d r4 = r5.b(r4)
            r4.i()
            java.lang.Throwable r4 = new java.lang.Throwable
            r4.<init>()
            r4.fillInStackTrace()
            return
    }

    private final void cleanupVideoForCard(android.view.TextureView r3, com.apple.android.music.figarometrics.events.ComponentRenderEvent r4) {
            r2 = this;
            android.view.TextureView$SurfaceTextureListener r2 = r3.getSurfaceTextureListener()
            boolean r0 = r2 instanceof Y7.d
            r1 = 0
            if (r0 == 0) goto Lc
            Y7.d r2 = (Y7.d) r2
            goto Ld
        Lc:
            r2 = r1
        Ld:
            if (r2 == 0) goto L23
            r2.e()
            r3.setSurfaceTextureListener(r1)
            if (r4 == 0) goto L23
            com.apple.android.music.metrics.b r2 = com.apple.android.music.metrics.b.INSTANCE
            r4.collectData()
            com.apple.android.music.metrics.f r2 = com.apple.android.music.metrics.f.f()
            r2.d(r4)
        L23:
            return
    }

    private static final p308oi.p countDownToLiveEvent_delegate$lambda$2(androidx.lifecycle.C r2, com.apple.android.music.listennow.ListenNowEpoxyController r3) {
            androidx.lifecycle.x r2 = E.a.g(r2)
            F7.r r0 = new F7.r
            r1 = 9
            r0.<init>(r3, r1)
            kotlin.jvm.internal.F r3 = new kotlin.jvm.internal.F
            r3.<init>()
            com.apple.android.music.utils.X0 r1 = new com.apple.android.music.utils.X0
            r1.<init>(r3, r2, r0)
            return r1
    }

    private static final kotlin.Unit countDownToLiveEvent_delegate$lambda$2$lambda$1(com.apple.android.music.listennow.ListenNowEpoxyController r3, p020ai.u r4) {
            java.lang.String r0 = "event"
            kotlin.jvm.internal.l.g(r4, r0)
            com.apple.android.music.listennow.ListenNowEpoxyController$d r0 = com.apple.android.music.listennow.ListenNowEpoxyController.EnumC3728d.END
            B r1 = r4.f29120b
            if (r1 != r0) goto L1a
            java.util.Objects.toString(r1)
            r4.toString()
            com.apple.android.music.listennow.ListenNowViewModel r0 = r3.mViewModel
            A r2 = r4.f29119a
            java.lang.String r2 = (java.lang.String) r2
            r0.invalidateLiveEventInflectionPoints(r2)
        L1a:
            java.util.Objects.toString(r1)
            r4.toString()
            com.apple.android.music.listennow.ListenNowViewModel r3 = r3.mViewModel
            r3.notifyRecommendationsUpdated()
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }

    private final androidx.lifecycle.K<java.lang.String[]> createMLArtworkObserver(com.apple.android.music.mediaapi.models.MediaEntity r2) {
            r1 = this;
            java.lang.Long r0 = r2.getPersistentId()
            if (r0 == 0) goto Lc
            com.apple.android.music.listennow.g r0 = new com.apple.android.music.listennow.g
            r0.<init>(r1, r2)
            return r0
        Lc:
            r1 = 0
            return r1
    }

    private static final void createMLArtworkObserver$lambda$51(com.apple.android.music.listennow.ListenNowEpoxyController r2, com.apple.android.music.mediaapi.models.MediaEntity r3, java.lang.String[] r4) {
            if (r4 == 0) goto L1c
            com.apple.android.music.listennow.ListenNowViewModel r2 = r2.mViewModel
            java.util.Map r2 = r2.getLocalMLArtworkURLCache()
            kotlin.Pair r0 = new kotlin.Pair
            int r1 = r3.getContentType()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Long r3 = r3.getPersistentId()
            r0.<init>(r1, r3)
            r2.put(r0, r4)
        L1c:
            return
    }

    public static /* synthetic */ com.airbnb.epoxy.AbstractC3235l d(com.apple.android.music.listennow.ListenNowEpoxyController r0, com.apple.android.music.mediaapi.models.Recommendation r1, com.apple.android.music.common.S0 r2, com.apple.android.music.mediaapi.models.MediaEntity r3, java.util.List r4) {
            com.airbnb.epoxy.l r0 = buildStandardSwoosh$lambda$41(r0, r1, r2, r3, r4)
            return r0
    }

    private static final p308oi.l debouncedLookupInflectionPoints_delegate$lambda$0(androidx.lifecycle.C r10, com.apple.android.music.listennow.ListenNowEpoxyController r11) {
            androidx.lifecycle.x r2 = E.a.g(r10)
            com.apple.android.music.listennow.ListenNowEpoxyController$d0 r3 = new com.apple.android.music.listennow.ListenNowEpoxyController$d0
            java.lang.String r8 = "lookupInflectionPoints(Ljava/util/Set;)V"
            r9 = 0
            r4 = 1
            java.lang.Class<com.apple.android.music.listennow.ListenNowEpoxyController> r6 = com.apple.android.music.listennow.ListenNowEpoxyController.class
            java.lang.String r7 = "lookupInflectionPoints"
            r5 = r11
            r3.<init>(r4, r5, r6, r7, r8, r9)
            kotlin.jvm.internal.F r1 = new kotlin.jvm.internal.F
            r1.<init>()
            com.apple.android.music.utils.V0 r0 = new com.apple.android.music.utils.V0
            r5 = r3
            r3 = 2000(0x7d0, double:9.88E-321)
            r0.<init>(r1, r2, r3, r5)
            return r0
    }

    public static /* synthetic */ Ah.a e() {
            Ah.a r0 = mCompDisposable_delegate$lambda$8()
            return r0
    }

    public static /* synthetic */ java.lang.CharSequence f(java.lang.String r0) {
            java.lang.CharSequence r0 = buildPowerSwoosh$lambda$40$lambda$37$lambda$36$lambda$32(r0)
            return r0
    }

    public static /* synthetic */ void g(com.apple.android.music.listennow.ListenNowEpoxyController r0, com.apple.android.music.v1 r1, com.airbnb.epoxy.AbstractC3235l.a r2) {
            buildCircleCoverShelf$lambda$87$lambda$84$lambda$83$lambda$82$lambda$79(r0, r1, r2)
            return
    }

    private final java.lang.String getChinAccessibilitySubtitle(com.apple.android.music.mediaapi.models.Playlist r8) {
            r7 = this;
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r8.getAttributes()
            r1 = 0
            if (r0 == 0) goto Lc
            java.lang.String r0 = r0.getPlaylistType()
            goto Ld
        Lc:
            r0 = r1
        Ld:
            java.lang.String r2 = "personal-mix"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L41
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r8.getAttributes()
            if (r0 == 0) goto L1f
            java.lang.String r1 = r0.getPlaylistType()
        L1f:
            java.lang.String r0 = "replay"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L41
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r8.getAttributes()
            if (r0 == 0) goto L38
            java.lang.Boolean r0 = r0.isChart()
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            goto L39
        L38:
            r0 = 0
        L39:
            if (r0 == 0) goto L3c
            goto L41
        L3c:
            java.lang.String r7 = r7.getChinSubtitle(r8)
            return r7
        L41:
            java.lang.String r0 = r8.getTitle()
            java.lang.String r7 = r7.getChinSubtitle(r8)
            java.lang.String[] r1 = new java.lang.String[]{r0, r7}
            Nj.B r5 = new Nj.B
            r7 = 5
            r5.<init>(r7)
            r3 = 0
            r4 = 0
            java.lang.String r2 = " "
            r6 = 30
            java.lang.String r7 = p042bi.n.b0(r1, r2, r3, r4, r5, r6)
            return r7
    }

    private static final java.lang.CharSequence getChinAccessibilitySubtitle$lambda$140(java.lang.String r1) {
            if (r1 == 0) goto La
            int r0 = r1.length()
            if (r0 != 0) goto L9
            goto La
        L9:
            return r1
        La:
            java.lang.String r1 = ""
            return r1
    }

    private final java.lang.String getChinDescription(com.apple.android.music.mediaapi.models.Playlist r1) {
            r0 = this;
            r0 = 0
            return r0
    }

    private final java.lang.String getChinSubtitle(com.apple.android.music.mediaapi.models.Playlist r1) {
            r0 = this;
            boolean r0 = r1.isFavoritePlaylist()
            if (r0 == 0) goto Lb
            java.lang.String r0 = r1.getSubtitle()
            return r0
        Lb:
            java.lang.String r0 = r1.getDescription()
            return r0
    }

    private final java.lang.String getChinTitle(com.apple.android.music.mediaapi.models.Playlist r3) {
            r2 = this;
            com.apple.android.music.mediaapi.models.internals.Attributes r2 = r3.getAttributes()
            r0 = 0
            if (r2 == 0) goto Lc
            java.lang.String r2 = r2.getPlaylistType()
            goto Ld
        Lc:
            r2 = r0
        Ld:
            java.lang.String r1 = "personal-mix"
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto L16
            return r0
        L16:
            com.apple.android.music.mediaapi.models.internals.Attributes r2 = r3.getAttributes()
            if (r2 == 0) goto L21
            java.lang.String r2 = r2.getPlaylistType()
            goto L22
        L21:
            r2 = r0
        L22:
            java.lang.String r1 = "replay"
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto L2b
            return r0
        L2b:
            com.apple.android.music.mediaapi.models.internals.Attributes r2 = r3.getAttributes()
            if (r2 == 0) goto L3c
            java.lang.Boolean r2 = r2.isChart()
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            boolean r2 = kotlin.jvm.internal.l.c(r2, r1)
            goto L3d
        L3c:
            r2 = 0
        L3d:
            if (r2 == 0) goto L40
            return r0
        L40:
            java.lang.String r2 = r3.getTitle()
            return r2
    }

    private final com.apple.android.music.listennow.ListenNowEpoxyController.C3727c getConcertTooltipConfig(com.apple.android.music.mediaapi.models.Recommendation r5) {
            r4 = this;
            ai.t r4 = p223ka.d.f62653a
            java.lang.String r4 = p202ja.r.c()
            int r0 = r4.length()
            r1 = 0
            if (r0 <= 0) goto Le
            goto Lf
        Le:
            r4 = r1
        Lf:
            java.util.Map r5 = r5.getRelationships()
            if (r5 == 0) goto L38
            java.lang.String r0 = "contents"
            java.lang.Object r5 = r5.get(r0)
            com.apple.android.music.mediaapi.models.internals.Relationship r5 = (com.apple.android.music.mediaapi.models.internals.Relationship) r5
            if (r5 == 0) goto L38
            com.apple.android.music.mediaapi.models.MediaEntity[] r5 = r5.getEntities()
            if (r5 == 0) goto L38
            java.lang.Object r5 = p042bi.n.S(r5)
            com.apple.android.music.mediaapi.models.MediaEntity r5 = (com.apple.android.music.mediaapi.models.MediaEntity) r5
            if (r5 == 0) goto L38
            com.apple.android.music.mediaapi.models.internals.Attributes r5 = r5.getAttributes()
            if (r5 == 0) goto L38
            com.apple.android.music.mediaapi.models.internals.EditorialNotes r5 = r5.getEditorialNotes()
            goto L39
        L38:
            r5 = r1
        L39:
            if (r5 == 0) goto L67
            java.lang.String r0 = r5.getName()
            java.lang.String r2 = r5.getShort()
            java.lang.String r5 = r5.getTagline()
            if (r0 == 0) goto L67
            boolean r3 = Gj.A.Q(r0)
            if (r3 == 0) goto L50
            goto L67
        L50:
            if (r2 == 0) goto L67
            boolean r3 = Gj.A.Q(r2)
            if (r3 == 0) goto L59
            goto L67
        L59:
            if (r5 == 0) goto L67
            boolean r3 = Gj.A.Q(r5)
            if (r3 == 0) goto L62
            goto L67
        L62:
            com.apple.android.music.listennow.ListenNowEpoxyController$c r1 = new com.apple.android.music.listennow.ListenNowEpoxyController$c
            r1.<init>(r4, r0, r2, r5)
        L67:
            return r1
    }

    private final p308oi.p<java.lang.Long, p020ai.u<java.lang.String, ? extends com.apple.android.music.listennow.ListenNowEpoxyController.EnumC3728d, ? extends java.util.Date>, kotlin.Unit> getCountDownToLiveEvent() {
            r0 = this;
            ai.k r0 = r0.countDownToLiveEvent$delegate
            java.lang.Object r0 = r0.getValue()
            oi.p r0 = (p308oi.p) r0
            return r0
    }

    private final p308oi.l<java.util.Set<java.lang.String>, kotlin.Unit> getDebouncedLookupInflectionPoints() {
            r0 = this;
            ai.k r0 = r0.debouncedLookupInflectionPoints$delegate
            java.lang.Object r0 = r0.getValue()
            oi.l r0 = (p308oi.l) r0
            return r0
    }

    private final int getInstanceCount(com.apple.android.music.mediaapi.models.MediaEntity r2, com.apple.android.music.mediaapi.models.MediaEntity r3) {
            r1 = this;
            java.lang.String r2 = r2.getId()
            java.lang.String r3 = r3.getId()
            java.lang.String r2 = A.c.d(r2, r3)
            java.util.Map<java.lang.String, java.lang.Integer> r3 = r1.duplicateIds
            java.lang.Object r3 = r3.get(r2)
            if (r3 != 0) goto L19
            r3 = 0
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
        L19:
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            int r3 = r3 + 1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            java.util.Map<java.lang.String, java.lang.Integer> r1 = r1.duplicateIds
            r1.put(r2, r0)
            return r3
    }

    private final Ah.a getMCompDisposable() {
            r0 = this;
            ai.k r0 = r0.mCompDisposable$delegate
            java.lang.Object r0 = r0.getValue()
            Ah.a r0 = (Ah.a) r0
            return r0
    }

    private final java.util.Set<androidx.recyclerview.widget.RecyclerView> getMImpressionRecyclerViews() {
            r0 = this;
            ai.k r0 = r0.mImpressionRecyclerViews$delegate
            java.lang.Object r0 = r0.getValue()
            java.util.Set r0 = (java.util.Set) r0
            return r0
    }

    private final java.util.Set<java.lang.String> getMRecommendationsToRefresh() {
            r0 = this;
            ai.k r0 = r0.mRecommendationsToRefresh$delegate
            java.lang.Object r0 = r0.getValue()
            java.util.Set r0 = (java.util.Set) r0
            return r0
    }

    private final java.util.Set<java.lang.String> getMRemovedRecommendedFriendIds() {
            r0 = this;
            ai.k r0 = r0.mRemovedRecommendedFriendIds$delegate
            java.lang.Object r0 = r0.getValue()
            java.util.Set r0 = (java.util.Set) r0
            return r0
    }

    private final Xa.c getMSocialHelper() {
            r0 = this;
            ai.k r0 = r0.mSocialHelper$delegate
            java.lang.Object r0 = r0.getValue()
            Xa.c r0 = (Xa.c) r0
            return r0
    }

    private final androidx.lifecycle.MutableLiveData<java.util.NavigableSet<p020ai.u<java.lang.String, com.apple.android.music.listennow.ListenNowEpoxyController.EnumC3728d, java.util.Date>>> getMUpcomingEventsLiveData() {
            r0 = this;
            ai.k r0 = r0.mUpcomingEventsLiveData$delegate
            java.lang.Object r0 = r0.getValue()
            androidx.lifecycle.MutableLiveData r0 = (androidx.lifecycle.MutableLiveData) r0
            return r0
    }

    private final java.lang.String getMetricsKind(com.apple.android.music.mediaapi.models.MediaEntity r2) {
            r1 = this;
            int r1 = r2.getContentType()
            r0 = 30
            if (r1 != r0) goto L16
            N8.c$c r1 = N8.c.Companion
            int r2 = r2.getContentType()
            r1.getClass()
            java.lang.String r1 = N8.c.C0128c.a(r2)
            return r1
        L16:
            java.lang.String r1 = r2.getKind()
            return r1
    }

    private final java.lang.String getPowerSwooshSubtitle(com.apple.android.music.mediaapi.models.MediaEntity r1) {
            r0 = this;
            boolean r0 = r1 instanceof com.apple.android.music.mediaapi.models.RadioStation
            if (r0 == 0) goto L2b
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r1.getAttributes()
            if (r0 == 0) goto L18
            com.apple.android.music.mediaapi.models.internals.Description r0 = r0.getDescription()
            if (r0 == 0) goto L18
            java.lang.String r0 = r0.getStandard()
            if (r0 != 0) goto L17
            goto L18
        L17:
            return r0
        L18:
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r1.getAttributes()
            if (r0 == 0) goto L29
            com.apple.android.music.mediaapi.models.internals.EditorialNotes r0 = r0.getEditorialNotes()
            if (r0 == 0) goto L29
            java.lang.String r0 = r0.getShort()
            return r0
        L29:
            r0 = 0
            return r0
        L2b:
            java.lang.String r0 = r1.getSubtitle()
            return r0
    }

    private final com.apple.android.music.common.S0 getViewController(android.content.Context r2, com.apple.android.music.mediaapi.models.MediaEntity r3) {
            r1 = this;
            com.apple.android.music.common.t0 r1 = new com.apple.android.music.common.t0
            r0 = 0
            r1.<init>(r2, r0)
            r1.f41771W = r3
            return r1
    }

    public static /* synthetic */ java.util.Set h() {
            java.util.Set r0 = mRecommendationsToRefresh_delegate$lambda$7()
            return r0
    }

    private final void handleTooltipDismiss() {
            r3 = this;
            ja.r r0 = p202ja.r.f60901a
            monitor-enter(r0)
            java.lang.Boolean r1 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L19
            p202ja.r.f60916q = r1     // Catch: java.lang.Throwable -> L19
            kotlin.Unit r2 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L19
            monitor-exit(r0)
            ja.E0 r0 = p202ja.r.f()
            O2.e$a<java.lang.Boolean> r2 = p202ja.r.f60913n
            r0.h(r2, r1)
            com.apple.android.music.listennow.ListenNowViewModel r3 = r3.mViewModel
            r3.notifyRecommendationsUpdated()
            return
        L19:
            r3 = move-exception
            monitor-exit(r0)
            throw r3
    }

    private final boolean hasExplanations(com.apple.android.music.mediaapi.models.Recommendation r5) {
            r4 = this;
            com.apple.android.music.mediaapi.models.internals.Attributes r4 = r5.getAttributes()
            r5 = 0
            if (r4 == 0) goto L26
            com.apple.android.music.mediaapi.models.internals.Display r4 = r4.getDisplay()
            if (r4 == 0) goto L26
            java.lang.String[] r4 = r4.getDecorations()
            if (r4 == 0) goto L26
            int r0 = r4.length
            r1 = r5
        L15:
            if (r1 >= r0) goto L26
            r2 = r4[r1]
            java.lang.String r3 = "explanation"
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L23
            r4 = 1
            return r4
        L23:
            int r1 = r1 + 1
            goto L15
        L26:
            return r5
    }

    public static /* synthetic */ java.lang.CharSequence i(java.lang.String r0) {
            java.lang.CharSequence r0 = getChinAccessibilitySubtitle$lambda$140(r0)
            return r0
    }

    public static /* synthetic */ java.util.Set j() {
            java.util.Set r0 = mRemovedRecommendedFriendIds_delegate$lambda$11()
            return r0
    }

    public static /* synthetic */ void k(com.apple.android.music.listennow.ListenNowEpoxyController r0, com.apple.android.music.mediaapi.models.Recommendation r1, int r2, N8.c.b r3, p054c8.b r4, p054c8.a r5, com.apple.android.music.common.recyclerview.AbsolutePeekCarousel r6, int r7) {
            buildCircleCoverShelf$lambda$87$lambda$84$lambda$73(r0, r1, r2, r3, r4, r5, r6, r7)
            return
    }

    public static /* synthetic */ kotlin.Unit l(com.apple.android.music.listennow.ListenNowEpoxyController r0, p020ai.u r1) {
            kotlin.Unit r0 = countDownToLiveEvent_delegate$lambda$2$lambda$1(r0, r1)
            return r0
    }

    private final void listenToMediaLibraryState() {
            r5 = this;
            Ah.a r0 = r5.getMCompDisposable()
            r0.d()
            com.apple.android.music.listennow.ListenNowEpoxyController$e0 r0 = new com.apple.android.music.listennow.ListenNowEpoxyController$e0
            r0.<init>(r5)
            java.lang.String r1 = com.apple.android.music.listennow.ListenNowEpoxyController.TAG
            r2 = 0
            Kh.o r2 = F9.o.l(r2, r0)
            J3.E r3 = new J3.E
            r4 = 4
            r3.<init>(r4)
            com.apple.android.music.common.D0 r4 = new com.apple.android.music.common.D0
            r1.getClass()
            r4.<init>()
            com.apple.android.music.common.D0$a r1 = r4.a()
            Hh.i r1 = r2.j(r3, r1)
            Ah.a r2 = r5.getMCompDisposable()
            r2.c(r0)
            Ah.a r5 = r5.getMCompDisposable()
            r5.c(r1)
            return
    }

    private static final void listenToMediaLibraryState$lambda$91(java.lang.Boolean r1) {
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    private final void logRecommendationImpression(com.apple.android.music.mediaapi.models.Recommendation r8, int r9, N8.c.b r10) {
            r7 = this;
            r4 = 0
            r5 = 0
            r1 = 0
            java.lang.String r3 = "shelf"
            r6 = 112(0x70, float:1.57E-43)
            r0 = r8
            r2 = r9
            N8.c$b r8 = com.apple.android.music.metrics.c.c(r0, r1, r2, r3, r4, r5, r6)
            java.lang.String r9 = r0.getRecommendationId()
            r8.f13245n = r9
            N8.d r9 = r7.impressionLogger
            if (r9 == 0) goto L1f
            N8.c r8 = r8.a()
            r1 = 0
            r9.k(r8, r1)
        L1f:
            if (r10 == 0) goto L30
            N8.d r7 = r7.impressionLogger
            if (r7 == 0) goto L30
            N8.c r8 = r10.a()
            java.lang.String r9 = r0.getId()
            r7.k(r8, r9)
        L30:
            return
    }

    private final void lookupInflectionPoints(java.util.Set<java.lang.String> r9) {
            r8 = this;
            r0 = 0
            r8.mInflectionPtRefreshRequested = r0
            r0 = r9
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto L6c
            r2 = r9
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            r5 = 0
            r6 = 0
            r3 = 0
            r4 = 0
            r7 = 63
            p042bi.v.j0(r2, r3, r4, r5, r6, r7)
            com.apple.android.music.listennow.ListenNowViewModel r1 = r8.mViewModel
            androidx.lifecycle.H r1 = r1.getLiveEventInflectionPointsLiveResult()
            java.lang.Object r1 = r1.getValue()
            com.apple.android.music.common.T0 r1 = (com.apple.android.music.common.T0) r1
            if (r1 == 0) goto L4f
            T r1 = r1.f40704c
            java.util.Map r1 = (java.util.Map) r1
            if (r1 == 0) goto L4f
            java.util.Iterator r3 = r9.iterator()
        L30:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L4f
            java.lang.Object r4 = r3.next()
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r4 = r1.get(r4)
            com.apple.android.music.mediaapi.models.internals.InflectionPoints r4 = (com.apple.android.music.mediaapi.models.internals.InflectionPoints) r4
            if (r4 == 0) goto L30
            r5 = 1
            boolean r4 = r4.isDirty(r5)
            if (r4 != 0) goto L30
            r3.remove()
            goto L30
        L4f:
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L6c
            r5 = 0
            r6 = 0
            r3 = 0
            r4 = 0
            r7 = 63
            p042bi.v.j0(r2, r3, r4, r5, r6, r7)
            com.apple.android.music.listennow.ListenNowViewModel r8 = r8.mViewModel
            java.util.Set r0 = p042bi.v.R0(r2)
            java.util.Collection r0 = (java.util.Collection) r0
            r8.lookupInflectionPoints(r0)
            r9.clear()
        L6c:
            return
    }

    public static /* synthetic */ com.airbnb.epoxy.AbstractC3235l m(com.apple.android.music.listennow.ListenNowEpoxyController r0, com.apple.android.music.mediaapi.models.Recommendation r1, com.apple.android.music.common.S0 r2, com.apple.android.music.mediaapi.models.MediaEntity r3, java.util.List r4) {
            com.airbnb.epoxy.l r0 = buildStandardSwoosh$lambda$44(r0, r1, r2, r3, r4)
            return r0
    }

    private static final Ah.a mCompDisposable_delegate$lambda$8() {
            Ah.a r0 = new Ah.a
            r0.<init>()
            return r0
    }

    private static final java.util.Set mImpressionRecyclerViews_delegate$lambda$9() {
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            return r0
    }

    private static final java.util.Set mRecommendationsToRefresh_delegate$lambda$7() {
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            return r0
    }

    private static final java.util.Set mRemovedRecommendedFriendIds_delegate$lambda$11() {
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            return r0
    }

    private static final Xa.c mSocialHelper_delegate$lambda$10() {
            Xa.c r0 = new Xa.c
            r0.<init>()
            return r0
    }

    private static final androidx.lifecycle.MutableLiveData mUpcomingEventsLiveData_delegate$lambda$6(androidx.lifecycle.C r2, com.apple.android.music.listennow.ListenNowEpoxyController r3) {
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            com.apple.android.music.listennow.h r1 = new com.apple.android.music.listennow.h
            r1.<init>(r3)
            r0.observe(r2, r1)
            return r0
    }

    private static final void mUpcomingEventsLiveData_delegate$lambda$6$lambda$5$lambda$4(com.apple.android.music.listennow.ListenNowEpoxyController r12, java.util.NavigableSet r13) {
            java.lang.String r0 = "updatedSet"
            kotlin.jvm.internal.l.g(r13, r0)
            r0 = 0
        L6:
            if (r0 != 0) goto L58
            java.lang.Object r1 = r13.pollFirst()
            ai.u r1 = (p020ai.u) r1
            if (r1 == 0) goto L58
            C r2 = r1.f29121c
            java.util.Date r2 = (java.util.Date) r2
            long r2 = r2.getTime()
            long r4 = java.lang.System.currentTimeMillis()
            long r2 = r2 - r4
            r4 = 1000(0x3e8, float:1.401E-42)
            long r4 = (long) r4
            long r4 = r2 / r4
            java.util.concurrent.TimeUnit r4 = java.util.concurrent.TimeUnit.MILLISECONDS
            r4.toMinutes(r2)
            B r5 = r1.f29120b
            java.util.Objects.toString(r5)
            r1.toString()
            r13.size()
            r9 = 0
            r10 = 0
            r7 = 0
            r8 = 0
            r11 = 63
            r6 = r13
            p042bi.v.j0(r6, r7, r8, r9, r10, r11)
            r7 = 0
            int r13 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r13 < 0) goto L50
            oi.p r13 = r12.getCountDownToLiveEvent()
            java.lang.Long r0 = java.lang.Long.valueOf(r2)
            r13.invoke(r0, r1)
            r13 = 1
            r0 = r13
            goto L56
        L50:
            r4.toMinutes(r2)
            r1.toString()
        L56:
            r13 = r6
            goto L6
        L58:
            return
    }

    public static /* synthetic */ void n(java.lang.Boolean r0) {
            listenToMediaLibraryState$lambda$91(r0)
            return
    }

    public static /* synthetic */ void o(com.apple.android.music.mediaapi.models.MediaEntity r0, com.apple.android.music.listennow.ListenNowEpoxyController r1, com.apple.android.music.mediaapi.models.Recommendation r2, com.apple.android.music.v1 r3, com.airbnb.epoxy.AbstractC3235l.a r4, int r5) {
            buildCircleCoverShelf$lambda$87$lambda$84$lambda$83$lambda$82$lambda$81(r0, r1, r2, r3, r4, r5)
            return
    }

    public static /* synthetic */ p308oi.p p(androidx.lifecycle.C r0, com.apple.android.music.listennow.ListenNowEpoxyController r1) {
            oi.p r0 = countDownToLiveEvent_delegate$lambda$2(r0, r1)
            return r0
    }

    private final com.apple.android.music.figarometrics.events.ComponentRenderEvent prepareVideoForCard(java.lang.String r7, android.view.TextureView r8, java.lang.String r9, java.lang.String r10, java.lang.String r11) {
            r6 = this;
            if (r7 == 0) goto L5a
            com.apple.android.music.figarometrics.events.ComponentRenderEvent r3 = new com.apple.android.music.figarometrics.events.ComponentRenderEvent
            r3.<init>(r10, r11)
            long r10 = java.lang.System.currentTimeMillis()
            r3.setComponentPlaceholderAppearTime(r10)
            Y7.d r0 = new Y7.d
            Y7.b r2 = r6.mMotionMgrRegistry
            r5 = 48
            r1 = r7
            r4 = r9
            r0.<init>(r1, r2, r3, r4, r5)
            U5.G r6 = new U5.G
            r7 = 4
            r6.<init>(r0, r7)
            int r7 = r8.getWidth()
            if (r7 <= 0) goto L2f
            int r7 = r8.getHeight()
            if (r7 <= 0) goto L2f
            r6.invoke(r8)
            goto L4d
        L2f:
            boolean r7 = r8.isLaidOut()
            if (r7 == 0) goto L45
            boolean r7 = r8.isLayoutRequested()
            if (r7 != 0) goto L45
            android.view.TextureView$SurfaceTextureListener r7 = r8.getSurfaceTextureListener()
            if (r7 != r0) goto L4d
            r6.invoke(r8)
            goto L4d
        L45:
            com.apple.android.music.listennow.ListenNowEpoxyController$i0 r7 = new com.apple.android.music.listennow.ListenNowEpoxyController$i0
            r7.<init>(r8, r0, r6)
            r8.addOnLayoutChangeListener(r7)
        L4d:
            r8.setSurfaceTextureListener(r0)
            android.graphics.SurfaceTexture r6 = r8.getSurfaceTexture()
            if (r6 == 0) goto L59
            r0.d(r6)
        L59:
            return r3
        L5a:
            r6 = 0
            return r6
    }

    private static final kotlin.Unit prepareVideoForCard$lambda$131$lambda$128(Y7.d r1, android.view.View r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            int r0 = r2.getWidth()
            int r2 = r2.getHeight()
            r1.f(r0, r2)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }

    public static /* synthetic */ void q(com.apple.android.music.listennow.ListenNowEpoxyController r0, java.util.NavigableSet r1) {
            mUpcomingEventsLiveData_delegate$lambda$6$lambda$5$lambda$4(r0, r1)
            return
    }

    public static /* synthetic */ kotlin.Unit r(com.apple.android.music.listennow.ListenNowEpoxyController r0) {
            kotlin.Unit r0 = addSectionHeader$lambda$24(r0)
            return r0
    }

    private final void refreshInflectionPoints() {
            r8 = this;
            r0 = 1
            r8.mInflectionPtRefreshRequested = r0
            com.apple.android.music.listennow.ListenNowViewModel r0 = r8.mViewModel
            androidx.lifecycle.H r0 = r0.getLiveEventInflectionPointsLiveResult()
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.common.T0 r0 = (com.apple.android.music.common.T0) r0
            r1 = 0
            if (r0 == 0) goto L5f
            T r0 = r0.f40704c
            java.util.Map r0 = (java.util.Map) r0
            if (r0 == 0) goto L5f
            java.util.LinkedHashSet r2 = new java.util.LinkedHashSet
            r2.<init>()
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L25:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L45
            java.lang.Object r3 = r0.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r4 = r3.getValue()
            com.apple.android.music.mediaapi.models.internals.InflectionPoints r4 = (com.apple.android.music.mediaapi.models.internals.InflectionPoints) r4
            boolean r4 = r4.isDirty(r1)
            if (r4 == 0) goto L25
            java.lang.Object r3 = r3.getKey()
            r2.add(r3)
            goto L25
        L45:
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto L5c
            r5 = 0
            r6 = 0
            r3 = 0
            r4 = 0
            r7 = 63
            p042bi.v.j0(r2, r3, r4, r5, r6, r7)
            oi.l r8 = r8.getDebouncedLookupInflectionPoints()
            r8.invoke(r2)
            return
        L5c:
            r8.mInflectionPtRefreshRequested = r1
            return
        L5f:
            r8.mInflectionPtRefreshRequested = r1
            return
    }

    public static /* synthetic */ void s(com.apple.android.music.listennow.ListenNowEpoxyController r0, com.apple.android.music.mediaapi.models.MediaEntity r1, java.lang.String[] r2) {
            createMLArtworkObserver$lambda$51(r0, r1, r2)
            return
    }

    private final void superHeroContainerA(com.airbnb.epoxy.X r1, p308oi.l<java.lang.Object, kotlin.Unit> r2, p308oi.l<? super com.airbnb.epoxy.AbstractC3235l.a, kotlin.Unit> r3, p308oi.l<? super com.airbnb.epoxy.AbstractC3235l.a, kotlin.Unit> r4, p308oi.q<? super com.airbnb.epoxy.AbstractC3245w<?>, ? super com.airbnb.epoxy.AbstractC3235l.a, ? super com.airbnb.epoxy.AbstractC3245w<?>, kotlin.Unit> r5) {
            r0 = this;
            com.apple.android.music.listennow.ListenNowEpoxyController$j0 r0 = new com.apple.android.music.listennow.ListenNowEpoxyController$j0
            r0.<init>(r3, r4, r5)
            r2.invoke(r0)
            r1.add(r0)
            return
    }

    public static /* synthetic */ void t(boolean r0, com.apple.android.music.C4193x0 r1, com.airbnb.epoxy.AbstractC3235l.a r2) {
            buildModels$lambda$22$lambda$21(r0, r1, r2)
            return
    }

    public static /* synthetic */ androidx.lifecycle.MutableLiveData u(androidx.lifecycle.C r0, com.apple.android.music.listennow.ListenNowEpoxyController r1) {
            androidx.lifecycle.MutableLiveData r0 = mUpcomingEventsLiveData_delegate$lambda$6(r0, r1)
            return r0
    }

    public static /* synthetic */ void v(p054c8.b r0, p054c8.a r1, com.apple.android.music.common.recyclerview.AbsolutePeekCarousel r2) {
            buildCircleCoverShelf$lambda$87$lambda$84$lambda$75(r0, r1, r2)
            return
    }

    public static /* synthetic */ void w(boolean r0, com.apple.android.music.C4193x0 r1, com.airbnb.epoxy.AbstractC3235l.a r2, int r3) {
            buildModels$lambda$22$lambda$17(r0, r1, r2, r3)
            return
    }

    public static /* synthetic */ Xa.c x() {
            Xa.c r0 = mSocialHelper_delegate$lambda$10()
            return r0
    }

    public static /* synthetic */ void y(com.apple.android.music.listennow.ListenNowEpoxyController r0, com.apple.android.music.mediaapi.models.Recommendation r1, int r2, N8.c.b r3, p054c8.a r4, com.apple.android.music.common.recyclerview.AbsolutePeekCarousel r5, int r6) {
            buildCircleCoverShelf$lambda$87$lambda$84$lambda$76(r0, r1, r2, r3, r4, r5, r6)
            return
    }

    public static /* synthetic */ void z(androidx.lifecycle.K r0, androidx.lifecycle.MutableLiveData r1, com.apple.android.music.M0 r2, com.airbnb.epoxy.AbstractC3235l.a r3) {
            buildPowerSwoosh$lambda$40$lambda$37$lambda$36$lambda$35(r0, r1, r2, r3)
            return
    }

    @Override // com.apple.android.music.common.recyclerview.Typed6EpoxyController
    public /* bridge */ /* synthetic */ void buildModels(java.util.List<? extends com.apple.android.music.mediaapi.models.Recommendation> r1, com.apple.android.music.mediaapi.models.SocialProfile r2, java.util.Map<java.lang.String, ? extends java.util.List<? extends com.apple.android.music.utils.C4175t0<? extends java.lang.String, com.apple.android.music.mediaapi.models.SocialProfile>>> r3, java.util.Map<java.lang.String, ? extends com.apple.android.music.mediaapi.models.internals.InflectionPoints> r4, com.apple.android.music.model.BaseCollectionItemView r5, com.apple.android.music.listennow.C3752b r6) {
            r0 = this;
            java.util.List r1 = (java.util.List) r1
            com.apple.android.music.mediaapi.models.SocialProfile r2 = (com.apple.android.music.mediaapi.models.SocialProfile) r2
            java.util.Map r3 = (java.util.Map) r3
            java.util.Map r4 = (java.util.Map) r4
            com.apple.android.music.model.BaseCollectionItemView r5 = (com.apple.android.music.model.BaseCollectionItemView) r5
            com.apple.android.music.listennow.b r6 = (com.apple.android.music.listennow.C3752b) r6
            r0.buildModels2(r1, r2, r3, r4, r5, r6)
            return
    }

    /* JADX INFO: renamed from: buildModels, reason: avoid collision after fix types in other method */
    public void buildModels2(java.util.List<? extends com.apple.android.music.mediaapi.models.Recommendation> r18, com.apple.android.music.mediaapi.models.SocialProfile r19, java.util.Map<java.lang.String, ? extends java.util.List<com.apple.android.music.utils.C4175t0<java.lang.String, com.apple.android.music.mediaapi.models.SocialProfile>>> r20, java.util.Map<java.lang.String, com.apple.android.music.mediaapi.models.internals.InflectionPoints> r21, com.apple.android.music.model.BaseCollectionItemView r22, com.apple.android.music.listennow.C3752b r23) {
            r17 = this;
            r0 = r17
            r1 = r19
            r2 = r22
            r8 = r23
            android.content.Context r3 = r0.mCtx
            r9 = 0
            com.apple.android.music.common.S0 r3 = r0.getViewController(r3, r9)
            if (r2 == 0) goto L2d
            com.apple.android.music.j0 r4 = new com.apple.android.music.j0
            r4.<init>()
            java.lang.String r5 = "banner"
            r4.p(r5)
            r4.t()
            r4.l = r2
            com.apple.android.music.listennow.ListenNowEpoxyController$s r5 = new com.apple.android.music.listennow.ListenNowEpoxyController$s
            r5.<init>(r3, r2)
            r4.t()
            r4.f43592k = r5
            r0.add(r4)
        L2d:
            android.content.Context r2 = r0.mCtx
            android.content.res.Resources r2 = r2.getResources()
            r4 = 2131034133(0x7f050015, float:1.7678775E38)
            boolean r2 = r2.getBoolean(r4)
            com.apple.android.music.x0 r4 = new com.apple.android.music.x0
            r4.<init>()
            java.lang.String r5 = "header"
            r4.p(r5)
            if (r2 != 0) goto L50
            android.content.Context r5 = r0.mCtx
            r6 = 2132018727(0x7f140627, float:1.9675769E38)
            java.lang.String r5 = r5.getString(r6)
            goto L51
        L50:
            r5 = r9
        L51:
            r4.t()
            r4.f51687y = r5
            android.content.Context r5 = r0.mCtx
            android.content.res.Resources r5 = r5.getResources()
            r6 = 2131034137(0x7f050019, float:1.7678783E38)
            boolean r5 = r5.getBoolean(r6)
            if (r5 == 0) goto L99
            if (r1 == 0) goto L6c
            java.lang.String r5 = r1.getImageUrl()
            goto L6d
        L6c:
            r5 = r9
        L6d:
            r4.t()
            r4.f51681H = r5
            if (r1 == 0) goto L7a
            java.lang.String r5 = r1.getArtworkBGColor()
            if (r5 != 0) goto L7c
        L7a:
            java.lang.String r5 = "#00000000"
        L7c:
            r4.t()
            r4.f51682L = r5
            if (r1 == 0) goto L88
            java.lang.String r5 = r1.getTitle()
            goto L89
        L88:
            r5 = r9
        L89:
            r4.t()
            r4.f51683M = r5
            com.apple.android.music.listennow.ListenNowEpoxyController$t r5 = new com.apple.android.music.listennow.ListenNowEpoxyController$t
            r5.<init>(r0, r1, r2, r3)
            r4.t()
            r4.f51685k = r5
            goto La3
        L99:
            com.apple.android.music.listennow.c r1 = new com.apple.android.music.listennow.c
            r1.<init>(r2)
            r4.t()
            r4.f51685k = r1
        La3:
            com.apple.android.music.listennow.f r1 = new com.apple.android.music.listennow.f
            r3 = 0
            r1.<init>(r2, r3)
            r4.t()
            r4.l = r1
            r0.add(r4)
            com.apple.android.medialibrary.library.MediaLibrary r1 = com.apple.android.medialibrary.library.a.d0()
            r10 = 0
            if (r1 == 0) goto Lc0
            com.apple.android.medialibrary.library.a r1 = (com.apple.android.medialibrary.library.a) r1
            boolean r1 = r1.r()
            r5 = r1
            goto Lc1
        Lc0:
            r5 = r10
        Lc1:
            java.util.Set<java.lang.String> r1 = r0.mInflectionPtsLookupIds
            r1.clear()
            java.util.TreeSet<ai.u<java.lang.String, com.apple.android.music.listennow.ListenNowEpoxyController$d, java.util.Date>> r1 = r0.mUpcomingLiveEvents
            r1.clear()
            if (r18 == 0) goto L1e9
            r1 = r18
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r11 = r1.iterator()
            r4 = r10
            r12 = r4
        Ld7:
            boolean r1 = r11.hasNext()
            if (r1 == 0) goto L1e8
            java.lang.Object r1 = r11.next()
            int r13 = r4 + 1
            if (r4 < 0) goto L1e4
            com.apple.android.music.mediaapi.models.Recommendation r1 = (com.apple.android.music.mediaapi.models.Recommendation) r1
            java.lang.String r2 = r1.getDisplayKind()
            android.content.Context r3 = r0.mCtx
            com.apple.android.music.common.S0 r3 = r0.getViewController(r3, r1)
            r1.getTitle()
            r14 = 1
            java.lang.String r7 = "ShelfItem"
            if (r2 == 0) goto L102
            int r6 = r2.hashCode()
            java.lang.String r15 = "PosterItem"
            switch(r6) {
                case -1597259960: goto L1bd;
                case -480924520: goto L195;
                case 7863855: goto L17f;
                case 588101240: goto L16d;
                case 1335902664: goto L15b;
                case 1428345466: goto L133;
                case 1741406708: goto L107;
                default: goto L102;
            }
        L102:
            r16 = r5
        L104:
            r5 = r3
            goto L16a
        L107:
            java.lang.String r6 = "MusicNotesHeroShelf"
            boolean r2 = r2.equals(r6)
            if (r2 == 0) goto L12e
            if (r8 == 0) goto L11d
            boolean r2 = r8.f45216a
            if (r2 != r14) goto L11d
            r2 = r20
            r6 = r5
            r7 = r14
        L119:
            r5 = r3
            r3 = r21
            goto L122
        L11d:
            r2 = r20
            r6 = r5
            r7 = r10
            goto L119
        L122:
            boolean r7 = r0.buildPowerSwoosh(r1, r2, r3, r4, r5, r6, r7)
            r0 = r17
            r16 = r6
            r6 = r7
        L12b:
            r7 = r15
            goto L1cd
        L12e:
            r16 = r5
            r0 = r17
            goto L104
        L133:
            r16 = r5
            r5 = r3
            java.lang.String r0 = "MusicSuperHeroShelf"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L141
            r0 = r17
            goto L16a
        L141:
            if (r8 == 0) goto L14f
            boolean r0 = r8.f45216a
            if (r0 != r14) goto L14f
            r0 = r17
            r2 = r20
            r3 = r21
            r6 = r14
            goto L156
        L14f:
            r0 = r17
            r2 = r20
            r3 = r21
            r6 = r10
        L156:
            r0.buildSuperHero(r1, r2, r3, r4, r5, r6)
            r6 = r10
            goto L12b
        L15b:
            r16 = r5
            r5 = r3
            java.lang.String r3 = "MusicCircleCoverShelf"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L167
            goto L16a
        L167:
            r0.buildCircleCoverShelf(r1, r4, r5)
        L16a:
            r6 = r10
            goto L1cd
        L16d:
            r16 = r5
            r5 = r3
            java.lang.String r3 = "MusicUpsellShelf"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L179
            goto L16a
        L179:
            r0.buildFriendsUpsell(r1, r4, r5)
            java.lang.String r7 = "EditorialHero"
            goto L16a
        L17f:
            r16 = r5
            r5 = r3
            java.lang.String r3 = "MusicConcertsEmptyShelf"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L18b
            goto L16a
        L18b:
            if (r8 == 0) goto L190
            j8.B r2 = r8.f45217b
            goto L191
        L190:
            r2 = r9
        L191:
            r0.buildInContentConcertTooltip(r1, r4, r5, r2)
            goto L16a
        L195:
            r16 = r5
            r5 = r3
            java.lang.String r3 = "MusicCoverShelf"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L1a1
            goto L16a
        L1a1:
            if (r8 == 0) goto L1ad
            j8.B r2 = r8.f45217b
            r6 = r2
            r3 = r4
            r4 = r5
            r5 = r16
            r2 = r20
            goto L1b4
        L1ad:
            r6 = r9
            r2 = r20
            r3 = r4
            r4 = r5
            r5 = r16
        L1b4:
            boolean r6 = r0.buildStandardSwoosh(r1, r2, r3, r4, r5, r6)
            r16 = r5
            r5 = r4
            r4 = r3
            goto L1cd
        L1bd:
            r16 = r5
            r5 = r3
            java.lang.String r3 = "MusicSocialCardShelf"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L1c9
            goto L16a
        L1c9:
            r0.buildRecommendedFriendsSwoosh(r1, r4, r5)
            goto L16a
        L1cd:
            r5.a(r7)
            java.util.Map r1 = com.apple.android.music.metrics.c.d(r1, r4)
            r5.p(r1)
            if (r12 != 0) goto L1de
            if (r6 == 0) goto L1dc
            goto L1de
        L1dc:
            r12 = r10
            goto L1df
        L1de:
            r12 = r14
        L1df:
            r4 = r13
            r5 = r16
            goto Ld7
        L1e4:
            p042bi.o.z()
            throw r9
        L1e8:
            r10 = r12
        L1e9:
            if (r10 == 0) goto L1ee
            r0.listenToMediaLibraryState()
        L1ee:
            return
    }

    public final N8.d getImpressionLogger() {
            r0 = this;
            N8.d r0 = r0.impressionLogger
            return r0
    }

    @Override // com.airbnb.epoxy.r
    public void onAttachedToRecyclerView(androidx.recyclerview.widget.RecyclerView r2) {
            r1 = this;
            java.lang.String r0 = "recyclerView"
            kotlin.jvm.internal.l.g(r2, r0)
            com.airbnb.epoxy.c0 r0 = r1.mModelBuildLstnr
            r1.removeModelBuildListener(r0)
            com.apple.android.music.listennow.ListenNowEpoxyController$h0 r0 = new com.apple.android.music.listennow.ListenNowEpoxyController$h0
            r0.<init>(r1)
            r1.addModelBuildListener(r0)
            r1.mModelBuildLstnr = r0
            com.airbnb.epoxy.M r0 = r1.mParentVisibilityTracker
            r0.c(r2)
            com.airbnb.epoxy.M r0 = r1.mParentVisibilityTracker
            r0.a(r2)
            N8.d r0 = r1.impressionLogger
            if (r0 == 0) goto L26
            r0.a(r2)
            goto L2d
        L26:
            java.util.Set r0 = r1.getMImpressionRecyclerViews()
            r0.add(r2)
        L2d:
            com.apple.android.music.listennow.ListenNowEpoxyController$f0 r0 = r1.mRecyclerViewAttachStateChangeListener
            r2.removeOnAttachStateChangeListener(r0)
            com.apple.android.music.listennow.ListenNowEpoxyController$f0 r1 = r1.mRecyclerViewAttachStateChangeListener
            r2.addOnAttachStateChangeListener(r1)
            androidx.recyclerview.widget.RecyclerView$n r1 = r2.getLayoutManager()
            boolean r2 = r1 instanceof androidx.recyclerview.widget.LinearLayoutManager
            if (r2 == 0) goto L42
            androidx.recyclerview.widget.LinearLayoutManager r1 = (androidx.recyclerview.widget.LinearLayoutManager) r1
            goto L43
        L42:
            r1 = 0
        L43:
            if (r1 == 0) goto L48
            r2 = 1
            r1.f33095b0 = r2
        L48:
            return
    }

    @Override // com.airbnb.epoxy.r
    public void onDetachedFromRecyclerView(androidx.recyclerview.widget.RecyclerView r2) {
            r1 = this;
            java.lang.String r0 = "recyclerView"
            kotlin.jvm.internal.l.g(r2, r0)
            com.airbnb.epoxy.c0 r0 = r1.mModelBuildLstnr
            r1.removeModelBuildListener(r0)
            r0 = 0
            r1.mModelBuildLstnr = r0
            com.airbnb.epoxy.M r0 = r1.mParentVisibilityTracker
            r0.c(r2)
            Ah.a r0 = r1.getMCompDisposable()
            r0.d()
            N8.d r0 = r1.impressionLogger
            if (r0 == 0) goto L21
            r0.m(r2)
            goto L28
        L21:
            java.util.Set r0 = r1.getMImpressionRecyclerViews()
            r0.remove(r2)
        L28:
            com.apple.android.music.listennow.ListenNowEpoxyController$f0 r1 = r1.mRecyclerViewAttachStateChangeListener
            r2.removeOnAttachStateChangeListener(r1)
            return
    }

    @Override // com.airbnb.epoxy.r
    public void onExceptionSwallowed(java.lang.RuntimeException r2) {
            r1 = this;
            java.lang.String r0 = "exception"
            kotlin.jvm.internal.l.g(r2, r0)
            super.onExceptionSwallowed(r2)
            return
    }

    public final void onListenNowTabShown() {
            r0 = this;
            r0.refreshInflectionPoints()
            return
    }

    public final void pauseMotion() {
            r0 = this;
            Y7.b r0 = r0.mMotionMgrRegistry
            r0.c()
            return
    }

    public final void restartMotion() {
            r0 = this;
            c8.c r0 = r0.mEpoxyVisRegistry
            r0.a()
            return
    }

    public final void setImpressionLogger(N8.d r2) {
            r1 = this;
            r1.impressionLogger = r2
            java.util.Set r1 = r1.getMImpressionRecyclerViews()
            java.util.Iterator r1 = r1.iterator()
        La:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L1f
            if (r2 == 0) goto L1b
            java.lang.Object r0 = r1.next()
            androidx.recyclerview.widget.RecyclerView r0 = (androidx.recyclerview.widget.RecyclerView) r0
            r2.a(r0)
        L1b:
            r1.remove()
            goto La
        L1f:
            return
    }
}
