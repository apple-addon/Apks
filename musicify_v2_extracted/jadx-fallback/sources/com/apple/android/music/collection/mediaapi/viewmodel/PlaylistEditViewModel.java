package com.apple.android.music.collection.mediaapi.viewmodel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000ø\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u0000 é\u00022\u00020\u0001:\u0002ê\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0018\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00160\u00152\b\b\u0002\u0010\u0014\u001a\u00020\b¢\u0006\u0004\b\u0018\u0010\u0019J\u001b\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\u001a\u001a\u00020\b¢\u0006\u0004\b\u001d\u0010\u001eJI\u0010'\u001a\u00020\r2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010!\u001a\u0004\u0018\u00010\u001f2\b\b\u0002\u0010#\u001a\u00020\"2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00102\u0010\b\u0002\u0010&\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010%¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\rH\u0014¢\u0006\u0004\b)\u0010*J\u000f\u0010,\u001a\u0004\u0018\u00010+¢\u0006\u0004\b,\u0010-J\u0015\u0010/\u001a\u00020\r2\u0006\u0010.\u001a\u00020\u0010¢\u0006\u0004\b/\u0010\u0013J\u0015\u00101\u001a\u00020\b2\u0006\u00100\u001a\u00020\u0010¢\u0006\u0004\b1\u00102J\r\u00103\u001a\u00020\r¢\u0006\u0004\b3\u0010*J\u0015\u00105\u001a\u00020\r2\u0006\u00104\u001a\u00020\u001f¢\u0006\u0004\b5\u00106J\u0015\u00108\u001a\u00020\r2\u0006\u00107\u001a\u00020\b¢\u0006\u0004\b8\u00109J\r\u0010:\u001a\u00020\b¢\u0006\u0004\b:\u0010\nJ\r\u0010;\u001a\u00020\b¢\u0006\u0004\b;\u0010\nJ\r\u0010<\u001a\u00020\b¢\u0006\u0004\b<\u0010\nJ\u0015\u0010?\u001a\u00020\r2\u0006\u0010>\u001a\u00020=¢\u0006\u0004\b?\u0010@J\r\u0010A\u001a\u00020\u0010¢\u0006\u0004\bA\u0010BJ\u0017\u0010D\u001a\u00020\r2\b\b\u0002\u0010C\u001a\u00020\b¢\u0006\u0004\bD\u00109J&\u0010G\u001a\u00020\r2\n\b\u0002\u0010E\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010F\u001a\u00020\bH\u0086@¢\u0006\u0004\bG\u0010HJ\u0017\u0010J\u001a\u00020I2\b\u00104\u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\bJ\u0010KJ\r\u0010L\u001a\u00020\r¢\u0006\u0004\bL\u0010*J\u0015\u0010N\u001a\u00020\r2\u0006\u0010M\u001a\u00020\b¢\u0006\u0004\bN\u00109J\u0015\u0010Q\u001a\u00020\r2\u0006\u0010P\u001a\u00020O¢\u0006\u0004\bQ\u0010RJ\r\u0010S\u001a\u00020\r¢\u0006\u0004\bS\u0010*J\r\u0010T\u001a\u00020\r¢\u0006\u0004\bT\u0010*J\r\u0010U\u001a\u00020\b¢\u0006\u0004\bU\u0010\nJ\u000f\u0010V\u001a\u00020\bH\u0007¢\u0006\u0004\bV\u0010WJ\r\u0010X\u001a\u00020\b¢\u0006\u0004\bX\u0010\nJ\u001d\u0010[\u001a\u00020\r2\u0006\u0010Y\u001a\u00020\u00102\u0006\u0010Z\u001a\u00020\u0010¢\u0006\u0004\b[\u0010\\J\u0015\u0010^\u001a\u00020\r2\u0006\u0010]\u001a\u00020\u0010¢\u0006\u0004\b^\u0010\u0013J\r\u0010_\u001a\u00020\b¢\u0006\u0004\b_\u0010\nJ\r\u0010`\u001a\u00020\b¢\u0006\u0004\b`\u0010\nJ\u0010\u0010b\u001a\u00020aH\u0086@¢\u0006\u0004\bb\u0010cJ\r\u0010d\u001a\u00020\r¢\u0006\u0004\bd\u0010*J\u001d\u0010f\u001a\u00020\r2\u0006\u0010e\u001a\u00020\b2\u0006\u00100\u001a\u00020\u0010¢\u0006\u0004\bf\u0010gJ\u0015\u0010h\u001a\u00020\r2\u0006\u0010e\u001a\u00020\b¢\u0006\u0004\bh\u00109J\u001f\u0010m\u001a\u00020\r2\b\u0010j\u001a\u0004\u0018\u00010i2\u0006\u0010l\u001a\u00020k¢\u0006\u0004\bm\u0010nJ\u000f\u0010o\u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\bo\u0010pJ\r\u0010q\u001a\u00020\r¢\u0006\u0004\bq\u0010*J\u000f\u0010r\u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\br\u0010pJ\u000f\u0010s\u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\bs\u0010pJ\u0015\u0010u\u001a\u00020\r2\u0006\u0010t\u001a\u00020\u001f¢\u0006\u0004\bu\u00106J\r\u0010v\u001a\u00020\u001f¢\u0006\u0004\bv\u0010pJ\u0015\u0010x\u001a\u00020\r2\u0006\u0010w\u001a\u00020\b¢\u0006\u0004\bx\u00109J\u0015\u0010{\u001a\u00020\r2\u0006\u0010z\u001a\u00020y¢\u0006\u0004\b{\u0010|J\u000f\u0010~\u001a\u0004\u0018\u00010}¢\u0006\u0004\b~\u0010\u007fJ\u001c\u0010\u0081\u0001\u001a\u00020\r2\t\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u001fH\u0002¢\u0006\u0005\b\u0081\u0001\u00106J\u001c\u0010\u0084\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u0083\u00010\u0082\u0001H\u0002¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J\u001c\u0010\u0088\u0001\u001a\u00030\u0087\u00012\u0007\u0010\u0086\u0001\u001a\u00020aH\u0002¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001J\u0011\u0010\u008a\u0001\u001a\u00020\rH\u0002¢\u0006\u0005\b\u008a\u0001\u0010*J\u0019\u0010\u008b\u0001\u001a\t\u0012\u0004\u0012\u00020\b0\u0082\u0001H\u0002¢\u0006\u0006\b\u008b\u0001\u0010\u0085\u0001J\u0014\u0010\u008c\u0001\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001J\u0015\u0010\u008f\u0001\u001a\u0005\u0018\u00010\u008e\u0001H\u0002¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J\u0012\u0010\u0091\u0001\u001a\u00020aH\u0002¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001J\u0019\u0010\u0093\u0001\u001a\u00020\r2\u0006\u0010t\u001a\u00020\u001fH\u0002¢\u0006\u0005\b\u0093\u0001\u00106J\u0011\u0010\u0094\u0001\u001a\u00020\rH\u0002¢\u0006\u0005\b\u0094\u0001\u0010*J\u0011\u0010\u0095\u0001\u001a\u00020\rH\u0002¢\u0006\u0005\b\u0095\u0001\u0010*J\u001b\u0010\u0097\u0001\u001a\u00020\u00102\u0007\u0010\u0096\u0001\u001a\u00020\u0010H\u0002¢\u0006\u0006\b\u0097\u0001\u0010\u0098\u0001J\u001b\u0010\u009a\u0001\u001a\u00020\r2\u0007\u0010\u0099\u0001\u001a\u00020}H\u0002¢\u0006\u0006\b\u009a\u0001\u0010\u009b\u0001J\u001c\u0010\u009d\u0001\u001a\u00020\r2\u0007\u0010\u009c\u0001\u001a\u00020\u000bH\u0082@¢\u0006\u0006\b\u009d\u0001\u0010\u009e\u0001J\u0011\u0010\u009f\u0001\u001a\u00020\rH\u0002¢\u0006\u0005\b\u009f\u0001\u0010*J(\u0010¢\u0001\u001a\u00020\r2\t\b\u0002\u0010 \u0001\u001a\u00020\b2\t\b\u0002\u0010¡\u0001\u001a\u00020\bH\u0002¢\u0006\u0006\b¢\u0001\u0010£\u0001J\u0019\u0010¤\u0001\u001a\u00020\r2\u0006\u0010P\u001a\u00020OH\u0002¢\u0006\u0005\b¤\u0001\u0010RJ\u001b\u0010¦\u0001\u001a\u00020\u001f2\u0007\u0010¥\u0001\u001a\u00020\u0010H\u0002¢\u0006\u0006\b¦\u0001\u0010§\u0001J\u001a\u0010©\u0001\u001a\u00020\r2\u0007\u0010¨\u0001\u001a\u00020\u001fH\u0002¢\u0006\u0005\b©\u0001\u00106J\u0011\u0010ª\u0001\u001a\u00020\rH\u0002¢\u0006\u0005\bª\u0001\u0010*J\u0011\u0010«\u0001\u001a\u00020\rH\u0002¢\u0006\u0005\b«\u0001\u0010*R\u001a\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\u000f\n\u0005\b\u0003\u0010¬\u0001\u001a\u0006\b\u00ad\u0001\u0010®\u0001R\u001e\u0010¯\u0001\u001a\t\u0012\u0004\u0012\u00020\b0\u0082\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¯\u0001\u0010°\u0001R\u001e\u0010±\u0001\u001a\t\u0012\u0004\u0012\u00020\b0\u0082\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b±\u0001\u0010°\u0001R\u001e\u0010²\u0001\u001a\t\u0012\u0004\u0012\u00020\b0\u0082\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b²\u0001\u0010°\u0001R\u001e\u0010³\u0001\u001a\t\u0012\u0004\u0012\u00020\b0\u0082\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b³\u0001\u0010°\u0001R#\u0010µ\u0001\u001a\t\u0012\u0004\u0012\u00020\b0´\u00018\u0006¢\u0006\u0010\n\u0006\bµ\u0001\u0010¶\u0001\u001a\u0006\b·\u0001\u0010¸\u0001R$\u0010º\u0001\u001a\n\u0012\u0005\u0012\u00030¹\u00010´\u00018\u0006¢\u0006\u0010\n\u0006\bº\u0001\u0010¶\u0001\u001a\u0006\b»\u0001\u0010¸\u0001R#\u0010½\u0001\u001a\t\u0012\u0004\u0012\u00020\u001f0¼\u00018\u0006¢\u0006\u0010\n\u0006\b½\u0001\u0010¾\u0001\u001a\u0006\b¿\u0001\u0010À\u0001R\u001d\u0010Â\u0001\u001a\u00030Á\u00018\u0006¢\u0006\u0010\n\u0006\bÂ\u0001\u0010Ã\u0001\u001a\u0006\bÄ\u0001\u0010\u0092\u0001R\u001f\u0010Æ\u0001\u001a\n\u0012\u0005\u0012\u00030Á\u00010Å\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÆ\u0001\u0010Ç\u0001R$\u0010È\u0001\u001a\n\u0012\u0005\u0012\u00030Á\u00010´\u00018\u0006¢\u0006\u0010\n\u0006\bÈ\u0001\u0010¶\u0001\u001a\u0006\bÉ\u0001\u0010¸\u0001R\u001c\u0010Ë\u0001\u001a\u0005\u0018\u00010Ê\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bË\u0001\u0010Ì\u0001R(\u0010Í\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0004\u0012\u00020}\u0018\u00010\u00160Å\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÍ\u0001\u0010Ç\u0001R+\u0010Î\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0004\u0012\u00020}\u0018\u00010\u00160´\u00018\u0006¢\u0006\u0010\n\u0006\bÎ\u0001\u0010¶\u0001\u001a\u0006\bÏ\u0001\u0010¸\u0001R'\u0010Ð\u0001\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bÐ\u0001\u0010Ñ\u0001\u001a\u0005\bÐ\u0001\u0010\n\"\u0005\bÒ\u0001\u00109R \u0010Ó\u0001\u001a\t\u0012\u0004\u0012\u00020\u001f0Å\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÓ\u0001\u0010Ç\u0001R#\u0010Ô\u0001\u001a\t\u0012\u0004\u0012\u00020\u001f0´\u00018\u0006¢\u0006\u0010\n\u0006\bÔ\u0001\u0010¶\u0001\u001a\u0006\bÕ\u0001\u0010¸\u0001R\u001b\u0010Ö\u0001\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÖ\u0001\u0010×\u0001R)\u0010Ø\u0001\u001a\u0004\u0018\u00010\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bØ\u0001\u0010Ù\u0001\u001a\u0005\bÚ\u0001\u0010p\"\u0005\bÛ\u0001\u00106R)\u0010Ü\u0001\u001a\u00020a8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÜ\u0001\u0010Ã\u0001\u001a\u0006\bÝ\u0001\u0010\u0092\u0001\"\u0006\bÞ\u0001\u0010ß\u0001R\u0019\u0010à\u0001\u001a\u00020a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bà\u0001\u0010Ã\u0001R\u0019\u0010á\u0001\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bá\u0001\u0010Ñ\u0001R\u001c\u0010ã\u0001\u001a\u0005\u0018\u00010â\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bã\u0001\u0010ä\u0001R*\u0010æ\u0001\u001a\u00030å\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bæ\u0001\u0010ç\u0001\u001a\u0006\bè\u0001\u0010é\u0001\"\u0006\bê\u0001\u0010ë\u0001R\u001b\u0010ì\u0001\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bì\u0001\u0010í\u0001R+\u0010î\u0001\u001a\u0004\u0018\u00010I8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bî\u0001\u0010ï\u0001\u001a\u0006\bð\u0001\u0010ñ\u0001\"\u0006\bò\u0001\u0010ó\u0001R*\u0010ô\u0001\u001a\u00030\u0083\u00018\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\bô\u0001\u0010õ\u0001\u001a\u0006\bö\u0001\u0010÷\u0001\"\u0006\bø\u0001\u0010ù\u0001R \u0010û\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010+0ú\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bû\u0001\u0010ü\u0001R \u0010ý\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010+0ú\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bý\u0001\u0010ü\u0001R!\u0010ÿ\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010þ\u00010Å\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÿ\u0001\u0010Ç\u0001R&\u0010\u0080\u0002\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010þ\u00010´\u00018\u0006¢\u0006\u0010\n\u0006\b\u0080\u0002\u0010¶\u0001\u001a\u0006\b\u0081\u0002\u0010¸\u0001R!\u0010\u0083\u0002\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u0082\u00020Å\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0083\u0002\u0010Ç\u0001R&\u0010\u0084\u0002\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u0082\u00020´\u00018\u0006¢\u0006\u0010\n\u0006\b\u0084\u0002\u0010¶\u0001\u001a\u0006\b\u0085\u0002\u0010¸\u0001R\u001b\u0010\u0086\u0002\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0086\u0002\u0010Ù\u0001R!\u0010\u0087\u0002\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0087\u0002\u0010\u0088\u0002R\u0019\u0010\u0089\u0002\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0089\u0002\u0010Ñ\u0001R\u001f\u0010\u008a\u0002\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008a\u0002\u0010\u0088\u0002R\u001b\u0010\u008b\u0002\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008b\u0002\u0010Ù\u0001R\u001a\u0010\u008d\u0002\u001a\u00030\u008c\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008d\u0002\u0010\u008e\u0002R\u001c\u0010\u0090\u0002\u001a\u0005\u0018\u00010\u008f\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0090\u0002\u0010\u0091\u0002R\u0019\u0010\u0092\u0002\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0092\u0002\u0010\u0093\u0002R\u001f\u0010\u0094\u0002\u001a\b\u0012\u0004\u0012\u00020\u00100\u00168\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0094\u0002\u0010\u0088\u0002R7\u0010\u0096\u0002\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u001f0\u0095\u00020ú\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0096\u0002\u0010ü\u0001\u001a\u0006\b\u0097\u0002\u0010\u0098\u0002\"\u0006\b\u0099\u0002\u0010\u009a\u0002R#\u0010\u009b\u0002\u001a\t\u0012\u0004\u0012\u00020\u00100Å\u00018\u0006¢\u0006\u0010\n\u0006\b\u009b\u0002\u0010Ç\u0001\u001a\u0006\b\u009c\u0002\u0010\u009d\u0002R\u0019\u0010\u009e\u0002\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009e\u0002\u0010Ñ\u0001R#\u0010\u009f\u0002\u001a\t\u0012\u0004\u0012\u00020\b0¼\u00018\u0006¢\u0006\u0010\n\u0006\b\u009f\u0002\u0010¾\u0001\u001a\u0006\b \u0002\u0010À\u0001R \u0010¡\u0002\u001a\t\u0012\u0004\u0012\u00020\u00100Å\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¡\u0002\u0010Ç\u0001R#\u0010¢\u0002\u001a\t\u0012\u0004\u0012\u00020\u00100´\u00018\u0006¢\u0006\u0010\n\u0006\b¢\u0002\u0010¶\u0001\u001a\u0006\b£\u0002\u0010¸\u0001R \u0010¤\u0002\u001a\t\u0012\u0004\u0012\u00020\u001f0Å\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¤\u0002\u0010Ç\u0001R#\u0010¥\u0002\u001a\t\u0012\u0004\u0012\u00020\u001f0´\u00018\u0006¢\u0006\u0010\n\u0006\b¥\u0002\u0010¶\u0001\u001a\u0006\b¦\u0002\u0010¸\u0001R \u0010§\u0002\u001a\t\u0012\u0004\u0012\u00020\"0Å\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b§\u0002\u0010Ç\u0001R\u0019\u0010¨\u0002\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¨\u0002\u0010\u0093\u0002R \u0010©\u0002\u001a\t\u0012\u0004\u0012\u00020\u000b0Å\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b©\u0002\u0010Ç\u0001R#\u0010ª\u0002\u001a\t\u0012\u0004\u0012\u00020\u000b0´\u00018\u0006¢\u0006\u0010\n\u0006\bª\u0002\u0010¶\u0001\u001a\u0006\b«\u0002\u0010¸\u0001R \u0010¬\u0002\u001a\t\u0012\u0004\u0012\u00020\u00100Å\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¬\u0002\u0010Ç\u0001R#\u0010\u00ad\u0002\u001a\t\u0012\u0004\u0012\u00020\u00100´\u00018\u0006¢\u0006\u0010\n\u0006\b\u00ad\u0002\u0010¶\u0001\u001a\u0006\b®\u0002\u0010¸\u0001R\"\u0010¯\u0002\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u001f0Å\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¯\u0002\u0010Ç\u0001R%\u0010°\u0002\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u001f0´\u00018\u0006¢\u0006\u0010\n\u0006\b°\u0002\u0010¶\u0001\u001a\u0006\b±\u0002\u0010¸\u0001R \u0010²\u0002\u001a\t\u0012\u0004\u0012\u00020\u001f0Å\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b²\u0002\u0010Ç\u0001R#\u0010³\u0002\u001a\t\u0012\u0004\u0012\u00020\u001f0´\u00018\u0006¢\u0006\u0010\n\u0006\b³\u0002\u0010¶\u0001\u001a\u0006\b´\u0002\u0010¸\u0001R!\u0010¶\u0002\u001a\n\u0012\u0005\u0012\u00030µ\u00020Å\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¶\u0002\u0010Ç\u0001R$\u0010·\u0002\u001a\n\u0012\u0005\u0012\u00030µ\u00020´\u00018\u0006¢\u0006\u0010\n\u0006\b·\u0002\u0010¶\u0001\u001a\u0006\b¸\u0002\u0010¸\u0001R2\u0010¹\u0002\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u001f0¼\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¹\u0002\u0010¾\u0001\u001a\u0006\bº\u0002\u0010À\u0001\"\u0006\b»\u0002\u0010¼\u0002R \u0010¾\u0002\u001a\t\u0012\u0005\u0012\u00030½\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¾\u0002\u0010\u0088\u0002R1\u0010Á\u0002\u001a\n\u0012\u0005\u0012\u00030À\u00020¿\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÁ\u0002\u0010Â\u0002\u001a\u0006\bÃ\u0002\u0010Ä\u0002\"\u0006\bÅ\u0002\u0010Æ\u0002R'\u0010Ç\u0002\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bÇ\u0002\u0010\u0093\u0002\u001a\u0005\bÈ\u0002\u0010B\"\u0005\bÉ\u0002\u0010\u0013R!\u0010Ë\u0002\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010Ê\u00020Å\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bË\u0002\u0010Ç\u0001R&\u0010Ì\u0002\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010Ê\u00020´\u00018\u0006¢\u0006\u0010\n\u0006\bÌ\u0002\u0010¶\u0001\u001a\u0006\bÍ\u0002\u0010¸\u0001R \u0010Ï\u0002\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00170Î\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÏ\u0002\u0010Ð\u0002R%\u0010Ò\u0002\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00170Ñ\u00028\u0006¢\u0006\u0010\n\u0006\bÒ\u0002\u0010Ó\u0002\u001a\u0006\bÔ\u0002\u0010Õ\u0002R\u001e\u0010Ö\u0002\u001a\t\u0012\u0004\u0012\u00020\b0Å\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÖ\u0002\u0010Ç\u0001R#\u0010×\u0002\u001a\t\u0012\u0004\u0012\u00020\b0´\u00018\u0006¢\u0006\u0010\n\u0006\b×\u0002\u0010¶\u0001\u001a\u0006\bØ\u0002\u0010¸\u0001R\u001b\u0010Ù\u0002\u001a\u0004\u0018\u00010I8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÙ\u0002\u0010ï\u0001R%\u0010M\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bM\u0010Ñ\u0001\u001a\u0005\bÚ\u0002\u0010\n\"\u0005\bÛ\u0002\u00109R!\u0010Þ\u0002\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010Ý\u00020Ü\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÞ\u0002\u0010ß\u0002R\u001f\u0010ã\u0002\u001a\u00020\b8FX\u0086\u0084\u0002¢\u0006\u000f\n\u0006\bà\u0002\u0010á\u0002\u001a\u0005\bâ\u0002\u0010\nR\u001c\u0010æ\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010+0\u00158F¢\u0006\b\u001a\u0006\bä\u0002\u0010å\u0002R\u001c\u0010è\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010+0\u00158F¢\u0006\b\u001a\u0006\bç\u0002\u0010å\u0002¨\u0006ë\u0002"}, d2 = {"Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", "app", "Landroidx/lifecycle/SavedStateHandle;", "savedStateHandle", "<init>", "(Landroid/app/Application;Landroidx/lifecycle/SavedStateHandle;)V", "", "hideUndoRedoButtons", "()Z", "Lcom/apple/android/music/collection/mediaapi/viewmodel/j;", "state", "", "setEditState", "(Lcom/apple/android/music/collection/mediaapi/viewmodel/j;)V", "", "speed", "setTypingSpeed", "(I)V", "refreshButtonClicked", "Landroidx/lifecycle/H;", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getSuggestedSongs", "(Z)Landroidx/lifecycle/H;", "isPlaylistTitleEmpty", "", "Ls7/z;", "getQuickActionData", "(Z)Ljava/util/List;", "", "queryText", "displayString", "LK9/a;", "action", "indexOfQuerySelected", "Lkotlin/Function0;", "onCollapseSheet", "doAnthemQuery", "(Ljava/lang/String;Ljava/lang/String;LK9/a;Ljava/lang/Integer;Loi/a;)V", "onCleared", "()V", "LJ9/a;", "getPlaylistSession", "()LJ9/a;", "posToRemove", "removeItemAtIndex", "itemPosition", "isTrackSelectedForDeletion", "(I)Z", "removeSelectedTracks", "description", "playlistDescriptionUpdated", "(Ljava/lang/String;)V", "isPublic", "playlistPublicStateUpdated", "(Z)V", "isPlaylistCollaborated", "isPlaylistHost", "isPlaylistCollaborator", "Landroid/content/Context;", "context", "goToEditCoverFragment", "(Landroid/content/Context;)V", "getCurrentCoverIndex", "()I", "customArtworkSet", "populateCoversData", "selectedArtwork", "finalSaveFromCovers", "savePlaylist", "(Ljava/lang/Integer;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LNj/r0;", "onSavePlaylist", "(Ljava/lang/String;)LNj/r0;", "endSession", "endTriggeredExternally", "setEndSessionTriggeredExternally", "Landroid/net/Uri;", "customArtworkUri", "updatePlaylistWithCroppedImage", "(Landroid/net/Uri;)V", "redo", "undo", "isNewPlaylist", "isEmptyState", "(Lz0/n;I)Z", "isEmpty", "from", "to", "moveItem", "(II)V", "position", "onSuggestedSongClicked", "isAnthemEnabled", "isFeatureInBeta", "", "getPlaylistDuration", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearSelectedIdsForDeletion", "isSelected", "selectTrackIndexForDeletion", "(ZI)V", "selectAllForDeletion", "Landroid/os/Bundle;", "arguments", "LO4/w;", "navCtrl", "startAddMusicMode", "(Landroid/os/Bundle;LO4/w;)V", "getMetricsPageId", "()Ljava/lang/String;", "resetErrorAfterDisplay", "getSessionId", "getRevisionId", "title", "setTitleToShow", "getDismissDialogTitle", "hasFocus", "onEditTextFocusChanged", "Lw7/q0;", "trackInfo", "onFirstTrackInfoChanged", "(Lw7/q0;)V", "Ln7/a$a;", "getDefaultCover", "()Ln7/a$a;", "url", "setFirstTrackArtwork", "LQj/g;", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "getPlaylistData", "()LQj/g;", "persistentId", "Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;", "getQueryCommand", "(J)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;", "loadPlaylistAndSession", "loadEditSession", "createMediaEntityToAdd", "()Lcom/apple/android/music/mediaapi/models/MediaEntity;", "Lcom/apple/android/music/mediaapi/models/Playlist;", "getExistingPlaylist", "()Lcom/apple/android/music/mediaapi/models/Playlist;", "getPlaylistPersistentId", "()J", "playlistTitleUpdated", "saveDescriptionToPlaylistSession", "savePlaylistPublicState", "recipeId", "getCoverPositionForRecipeId", "(I)I", "artworkCover", "savePlaylistExpression", "(Ln7/a$a;)V", "editPlaylistState", "onEditPlaylistStateChanged", "(Lcom/apple/android/music/collection/mediaapi/viewmodel/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateEditStateOnQuerySubmissionEvent", "isAnimationInProgress", "isDataLoaded", "updateEditStateOnQueryProcessingEvent", "(ZZ)V", "updateCustomArtworkInPlaylistSession", "stage", "getGenerationLoadingMessage", "(I)Ljava/lang/String;", "message", "setGenerationLoadingMessage", "startGeneratingLoadingMessages", "resetGenerationLoadingMessage", "Landroid/app/Application;", "getApp", "()Landroid/app/Application;", "increaseContrast", "LQj/g;", "appMotionEnabled", "reduceMotionEnabled", "systemMotionEnabledFlow", "LQj/x0;", "motionEnabled", "LQj/x0;", "getMotionEnabled", "()LQj/x0;", "LTa/n0;", "shaderState", "getShaderState", "Lz0/t0;", "firstTrackArtwork", "Lz0/t0;", "getFirstTrackArtwork", "()Lz0/t0;", "LV0/y;", "initialBackgroundColor", "J", "getInitialBackgroundColor-0d7_KjU", "LQj/j0;", "_firstTrackColor", "LQj/j0;", "firstTrackColor", "getFirstTrackColor", "Lcom/apple/android/music/collection/mediaapi/viewmodel/z;", "suggestedSongsRepo", "Lcom/apple/android/music/collection/mediaapi/viewmodel/z;", "_artworkCovers", "artworkCovers", "getArtworkCovers", "isEditMetaDataOnly", "Z", "setEditMetaDataOnly", "_titleToShow", "titleToShow", "getTitleToShow", "playlistBeingEdited", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "newDescription", "Ljava/lang/String;", "getNewDescription", "setNewDescription", "pid", "getPid", "setPid", "(J)V", "parentPid", "isAddItemToPlaylist", "Lcom/apple/android/music/model/CollectionItemView;", "itemToAddToPlaylist", "Lcom/apple/android/music/model/CollectionItemView;", "Lcom/apple/android/music/utils/w0;", "launchMode", "Lcom/apple/android/music/utils/w0;", "getLaunchMode", "()Lcom/apple/android/music/utils/w0;", "setLaunchMode", "(Lcom/apple/android/music/utils/w0;)V", "playlistEditSession", "LJ9/a;", "playlistSaveJob", "LNj/r0;", "getPlaylistSaveJob", "()LNj/r0;", "setPlaylistSaveJob", "(LNj/r0;)V", "pageResponse", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "getPageResponse", "()Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "setPageResponse", "(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)V", "Landroidx/lifecycle/MutableLiveData;", "_startEditSessionLiveData", "Landroidx/lifecycle/MutableLiveData;", "_endEditSessionLiveData", "Lcom/apple/android/medialibrary/playlist/events/b;", "_errorEventFlow", "errorEventFlow", "getErrorEventFlow", "LK6/b;", "_safetyMessage", "safetyMessage", "getSafetyMessage", "playlistImageUrl", "playlistImageUrls", "Ljava/util/List;", "isCollaboratedPlaylist", "coversColors", "firstItemId", "Ln7/a$d;", "initState", "Ln7/a$d;", "Lcom/apple/android/music/model/CoverArtworkRecipe;", "coverArtworkRecipe", "Lcom/apple/android/music/model/CoverArtworkRecipe;", "currentGeneratedArtRecipeId", "I", "indicesSelectedForDeletion", "", "liveImageUrls", "getLiveImageUrls", "()Landroidx/lifecycle/MutableLiveData;", "setLiveImageUrls", "(Landroidx/lifecycle/MutableLiveData;)V", "numTrackSelectedForDeletion", "getNumTrackSelectedForDeletion", "()LQj/j0;", "initPlaylistPublicState", "playlistPublicSwitchState", "getPlaylistPublicSwitchState", "_numOfItemsInSession", "numOfItemsInSession", "getNumOfItemsInSession", "_anthemUpdate", "anthemUpdate", "getAnthemUpdate", "_anthemAction", "containerCollaboratorStatus", "_editState", "editState", "getEditState", "_typingSpeed", "typingSpeed", "getTypingSpeed", "_rationaleState", "rationaleState", "getRationaleState", "_generationMessage", "generationMessage", "getGenerationMessage", "LUa/e;", "_cpuLoadState", "cpuLoadState", "getCpuLoadState", "loadingText", "getLoadingText", "setLoadingText", "(Lz0/t0;)V", "Lcom/apple/android/music/mediaapi/models/anthem/Edits;", "anthemSuggestions", "LM0/q;", "Lw7/f;", "ideasList", "LM0/q;", "getIdeasList", "()LM0/q;", "setIdeasList", "(LM0/q;)V", "coverSelected", "getCoverSelected", "setCoverSelected", "Lcom/apple/android/music/collection/mediaapi/viewmodel/t;", "_queryEventForMetrics", "queryEventForMetrics", "getQueryEventForMetrics", "LQj/i0;", "_suggestedSongsMetrics", "LQj/i0;", "LQj/n0;", "suggestedSongsMetrics", "LQj/n0;", "getSuggestedSongsMetrics", "()LQj/n0;", "_data", "data", "getData", "generationMessageJob", "getEndTriggeredExternally", "setEndTriggeredExternally", "Landroidx/lifecycle/K;", "Lcom/apple/android/medialibrary/playlist/events/f;", "sessionObserver", "Landroidx/lifecycle/K;", "hidePublicSwitch$delegate", "Lai/k;", "getHidePublicSwitch", "hidePublicSwitch", "getStartEditSessionLiveData", "()Landroidx/lifecycle/H;", "startEditSessionLiveData", "getEndEditSessionLiveData", "endEditSessionLiveData", "Companion", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlaylistEditViewModel extends androidx.lifecycle.AndroidViewModel {
    public static final int $stable = 8;
    public static final java.lang.String CLIENT_NETWORKISSUE_IDENTIFIED = "client_network";
    public static final java.lang.String CLIENT_REFRESH_ALL_NO_MIN_COUNT = "no_min_count_to_refresh";
    public static final com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.a Companion = null;
    private static final long GENERATION_MESSAGE_DURATION = 3000;
    private static final long GENERATION_MESSAGE_DURATION_2 = 7000;
    private static final java.lang.String METRICS_PLAYLISTEDIT_NEWPLAYLIST_PAGE_ID = "NewPlaylist";
    public static final int REFRESH_ALL_MIN_COUNT = 1;
    private static final java.lang.String TAG = "PlaylistEditViewModel";
    private Qj.j0<K9.a> _anthemAction;
    private Qj.j0<java.lang.String> _anthemUpdate;
    private Qj.j0<java.util.List<p277n7.a.C0776a>> _artworkCovers;
    private Qj.j0<Ua.EnumC2454e> _cpuLoadState;
    private final Qj.j0<java.lang.Boolean> _data;
    private Qj.j0<com.apple.android.music.collection.mediaapi.viewmodel.j> _editState;
    private final androidx.lifecycle.MutableLiveData<J9.a> _endEditSessionLiveData;
    private final Qj.j0<com.apple.android.medialibrary.playlist.events.b> _errorEventFlow;
    private final Qj.j0<V0.C2558y> _firstTrackColor;
    private Qj.j0<java.lang.String> _generationMessage;
    private Qj.j0<java.lang.Integer> _numOfItemsInSession;
    private final Qj.j0<com.apple.android.music.collection.mediaapi.viewmodel.t> _queryEventForMetrics;
    private Qj.j0<java.lang.String> _rationaleState;
    private final Qj.j0<K6.b> _safetyMessage;
    private final androidx.lifecycle.MutableLiveData<J9.a> _startEditSessionLiveData;
    private final Qj.i0<com.apple.android.music.mediaapi.models.MediaEntity> _suggestedSongsMetrics;
    private Qj.j0<java.lang.String> _titleToShow;
    private Qj.j0<java.lang.Integer> _typingSpeed;
    private java.util.List<com.apple.android.music.mediaapi.models.anthem.Edits> anthemSuggestions;
    private final Qj.x0<java.lang.String> anthemUpdate;
    private final android.app.Application app;
    private final Qj.InterfaceC1832g<java.lang.Boolean> appMotionEnabled;
    private final Qj.x0<java.util.List<p277n7.a.C0776a>> artworkCovers;
    private int containerCollaboratorStatus;
    private com.apple.android.music.model.CoverArtworkRecipe coverArtworkRecipe;
    private int coverSelected;
    private java.util.List<java.lang.String> coversColors;
    private final Qj.x0<Ua.EnumC2454e> cpuLoadState;
    private int currentGeneratedArtRecipeId;
    private final Qj.x0<java.lang.Boolean> data;
    private final Qj.x0<com.apple.android.music.collection.mediaapi.viewmodel.j> editState;
    private boolean endTriggeredExternally;
    private final Qj.x0<com.apple.android.medialibrary.playlist.events.b> errorEventFlow;
    private java.lang.String firstItemId;
    private final p506z0.InterfaceC7000t0<java.lang.String> firstTrackArtwork;
    private final Qj.x0<V0.C2558y> firstTrackColor;
    private final Qj.x0<java.lang.String> generationMessage;
    private Nj.InterfaceC1721r0 generationMessageJob;
    private final p020ai.k hidePublicSwitch$delegate;
    private M0.q<p453w7.C6569f> ideasList;
    private final Qj.InterfaceC1832g<java.lang.Boolean> increaseContrast;
    private java.util.List<java.lang.Integer> indicesSelectedForDeletion;
    private boolean initPlaylistPublicState;
    private n7.a.d initState;
    private final long initialBackgroundColor;
    private boolean isAddItemToPlaylist;
    private boolean isCollaboratedPlaylist;
    private boolean isEditMetaDataOnly;
    private com.apple.android.music.model.CollectionItemView itemToAddToPlaylist;
    private com.apple.android.music.utils.EnumC4181w0 launchMode;
    private androidx.lifecycle.MutableLiveData<java.lang.String[]> liveImageUrls;
    private p506z0.InterfaceC7000t0<java.lang.String> loadingText;
    private final Qj.x0<java.lang.Boolean> motionEnabled;
    private java.lang.String newDescription;
    private final Qj.x0<java.lang.Integer> numOfItemsInSession;
    private final Qj.j0<java.lang.Integer> numTrackSelectedForDeletion;
    public com.apple.android.music.mediaapi.repository.MediaApiResponse pageResponse;
    private long parentPid;
    private long pid;
    private com.apple.android.music.mediaapi.models.MediaEntity playlistBeingEdited;
    private J9.a playlistEditSession;
    private java.lang.String playlistImageUrl;
    private java.util.List<java.lang.String> playlistImageUrls;
    private final p506z0.InterfaceC7000t0<java.lang.Boolean> playlistPublicSwitchState;
    private Nj.InterfaceC1721r0 playlistSaveJob;
    private final Qj.x0<com.apple.android.music.collection.mediaapi.viewmodel.t> queryEventForMetrics;
    private final Qj.x0<java.lang.String> rationaleState;
    private final Qj.InterfaceC1832g<java.lang.Boolean> reduceMotionEnabled;
    private final Qj.x0<K6.b> safetyMessage;
    private final androidx.lifecycle.K<com.apple.android.medialibrary.playlist.events.f> sessionObserver;
    private final Qj.x0<Ta.n0> shaderState;
    private final Qj.n0<com.apple.android.music.mediaapi.models.MediaEntity> suggestedSongsMetrics;
    private com.apple.android.music.collection.mediaapi.viewmodel.z suggestedSongsRepo;
    private final Qj.InterfaceC1832g<java.lang.Boolean> systemMotionEnabledFlow;
    private final Qj.x0<java.lang.String> titleToShow;
    private final Qj.x0<java.lang.Integer> typingSpeed;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f39446a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f39447b = null;

        static {
                K9.b[] r0 = K9.b.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                r1 = 1
                K9.b r2 = K9.b.IDEAS     // Catch: java.lang.NoSuchFieldError -> L10
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r0[r2] = r1     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                r2 = 2
                K9.b r3 = K9.b.UNDO     // Catch: java.lang.NoSuchFieldError -> L19
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r0[r3] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                r3 = 3
                K9.b r4 = K9.b.REDO     // Catch: java.lang.NoSuchFieldError -> L22
                int r4 = r4.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r0[r4] = r3     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                K9.b r4 = K9.b.QUERY     // Catch: java.lang.NoSuchFieldError -> L2b
                int r4 = r4.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r5 = 4
                r0[r4] = r5     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                K9.b r4 = K9.b.INITIALIZE     // Catch: java.lang.NoSuchFieldError -> L34
                int r4 = r4.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                r5 = 5
                r0[r4] = r5     // Catch: java.lang.NoSuchFieldError -> L34
            L34:
                K9.b r4 = K9.b.MOVE     // Catch: java.lang.NoSuchFieldError -> L3d
                int r4 = r4.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3d
                r5 = 6
                r0[r4] = r5     // Catch: java.lang.NoSuchFieldError -> L3d
            L3d:
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.b.f39446a = r0
                com.apple.android.music.collection.mediaapi.viewmodel.j[] r0 = com.apple.android.music.collection.mediaapi.viewmodel.j.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.music.collection.mediaapi.viewmodel.j r4 = com.apple.android.music.collection.mediaapi.viewmodel.j.GENERATING     // Catch: java.lang.NoSuchFieldError -> L4e
                int r4 = r4.ordinal()     // Catch: java.lang.NoSuchFieldError -> L4e
                r0[r4] = r1     // Catch: java.lang.NoSuchFieldError -> L4e
            L4e:
                com.apple.android.music.collection.mediaapi.viewmodel.j r1 = com.apple.android.music.collection.mediaapi.viewmodel.j.GENERATED_TRACKS_LOADED     // Catch: java.lang.NoSuchFieldError -> L56
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L56
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L56
            L56:
                com.apple.android.music.collection.mediaapi.viewmodel.j r1 = com.apple.android.music.collection.mediaapi.viewmodel.j.ERROR     // Catch: java.lang.NoSuchFieldError -> L5e
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L5e
                r0[r1] = r3     // Catch: java.lang.NoSuchFieldError -> L5e
            L5e:
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.b.f39447b = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$doAnthemQuery$1", f = "PlaylistEditViewModel.kt", l = {719}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel f39448a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public K9.a f39449b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f39450c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f39451d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ K9.a f39452e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f39453f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel f39454g;

        public c(java.lang.String r1, K9.a r2, java.lang.String r3, com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r4, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.c> r5) {
                r0 = this;
                r0.f39451d = r1
                r0.f39452e = r2
                r0.f39453f = r3
                r0.f39454g = r4
                r1 = 2
                r0.<init>(r1, r5)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
                r6 = this;
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$c r0 = new com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$c
                java.lang.String r3 = r6.f39453f
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r4 = r6.f39454g
                java.lang.String r1 = r6.f39451d
                K9.a r2 = r6.f39452e
                r5 = r8
                r0.<init>(r1, r2, r3, r4, r5)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$c r0 = (com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.c) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f39450c
                r2 = 1
                if (r1 == 0) goto L19
                if (r1 != r2) goto L11
                K9.a r0 = r5.f39449b
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r5 = r5.f39448a
                p020ai.r.b(r6)
                goto L4b
            L11:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L19:
                p020ai.r.b(r6)
                K9.a r6 = r5.f39452e
                java.lang.String r1 = r5.f39451d
                if (r1 != 0) goto L2c
                K9.a r1 = K9.a.QUERY
                if (r6 == r1) goto L2b
                java.lang.String r1 = r6.getTitle()
                goto L2c
            L2b:
                r1 = 0
            L2c:
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.access$getTAG$cp()
                java.util.Objects.toString(r6)
                if (r1 == 0) goto L54
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r3 = r5.f39454g
                J9.a r4 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.access$getPlaylistEditSession$p(r3)
                if (r4 == 0) goto L4d
                r5.f39448a = r3
                r5.f39449b = r6
                r5.f39450c = r2
                kotlin.Unit r5 = r4.j(r1, r6)
                if (r5 != r0) goto L49
                return r0
            L49:
                r0 = r6
                r5 = r3
            L4b:
                r3 = r5
                r6 = r0
            L4d:
                Qj.j0 r5 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.access$get_anthemAction$p(r3)
                r5.setValue(r6)
            L54:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$firstTrackColor$1", f = "PlaylistEditViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p308oi.q<V0.C2558y, Ta.n0, kotlin.coroutines.Continuation<? super V0.C2558y>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ long f39455a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Ta.n0 f39456b;

        @Override // p308oi.q
        public final java.lang.Object invoke(V0.C2558y r3, Ta.n0 r4, kotlin.coroutines.Continuation<? super V0.C2558y> r5) {
                r2 = this;
                V0.y r3 = (V0.C2558y) r3
                long r2 = r3.f23313a
                Ta.n0 r4 = (Ta.n0) r4
                kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$d r0 = new com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$d
                r1 = 3
                r0.<init>(r1, r5)
                r0.f39455a = r2
                r0.f39456b = r4
                kotlin.Unit r2 = kotlin.Unit.f62964a
                java.lang.Object r2 = r0.invokeSuspend(r2)
                return r2
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r3) {
                r2 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r3)
                long r0 = r2.f39455a
                Ta.n0 r2 = r2.f39456b
                Ta.n0$c r3 = Ta.n0.c.f21363a
                boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
                if (r2 == 0) goto L13
                long r0 = V0.C2558y.f23310h
            L13:
                V0.y r2 = new V0.y
                r2.<init>(r0)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel", f = "PlaylistEditViewModel.kt", l = {1305}, m = "getPlaylistDuration")
    public static final class e extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f39457a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel f39458b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f39459c;

        public e(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.e> r2) {
                r0 = this;
                r0.f39458b = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f39457a = r2
                int r2 = r1.f39459c
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f39459c = r2
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r2 = r1.f39458b
                java.lang.Object r1 = r2.getPlaylistDuration(r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$getSuggestedSongs$1", f = "PlaylistEditViewModel.kt", l = {555}, m = "invokeSuspend")
    public static final class f extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39460a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel f39461b;

        public f(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.f> r2) {
                r0 = this;
                r0.f39461b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$f r1 = new com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$f
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r0 = r0.f39461b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$f r0 = (com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.f) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f39460a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L28
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r4 = r3.f39461b
                Qj.i0 r4 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.access$get_suggestedSongsMetrics$p(r4)
                r3.f39460a = r2
                r1 = 0
                java.lang.Object r3 = r4.emit(r1, r3)
                if (r3 != r0) goto L28
                return r0
            L28:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$loadEditSession$1", f = "PlaylistEditViewModel.kt", l = {582, 585, 625, 631}, m = "invokeSuspend")
    public static final class g extends p150gi.i implements p308oi.p<Qj.InterfaceC1833h<? super java.lang.Boolean>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.mediaapi.models.MediaEntity f39462a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public com.apple.android.medialibrary.library.MediaLibrary f39463b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f39464c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f39465d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel f39466e;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Qj.InterfaceC1833h<java.lang.Boolean> f39467a;

            public a(Qj.InterfaceC1833h<? super java.lang.Boolean> r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f39467a = r1
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                    r0 = this;
                    java.lang.Boolean r1 = (java.lang.Boolean) r1
                    r1.booleanValue()
                    Qj.h<java.lang.Boolean> r0 = r0.f39467a
                    java.lang.Object r0 = r0.emit(r1, r2)
                    fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                    if (r0 != r1) goto L10
                    return r0
                L10:
                    kotlin.Unit r0 = kotlin.Unit.f62964a
                    return r0
            }
        }

        public g(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.g> r2) {
                r0 = this;
                r0.f39466e = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$g r0 = new com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$g
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r1 = r1.f39466e
                r0.<init>(r1, r3)
                r0.f39465d = r2
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super java.lang.Boolean> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$g r0 = (com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.g) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r23) {
                r22 = this;
                r0 = r22
                r1 = 4
                fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
                int r3 = r0.f39464c
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r4 = r0.f39466e
                r5 = 3
                r6 = 2
                r7 = 0
                r8 = 1
                if (r3 == 0) goto L32
                if (r3 == r8) goto L25
                if (r3 == r6) goto L20
                if (r3 == r5) goto L20
                if (r3 != r1) goto L18
                goto L20
            L18:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L20:
                p020ai.r.b(r23)
                goto L171
            L25:
                com.apple.android.medialibrary.library.MediaLibrary r1 = r0.f39463b
                com.apple.android.music.mediaapi.models.MediaEntity r3 = r0.f39462a
                java.lang.Object r5 = r0.f39465d
                Qj.h r5 = (Qj.InterfaceC1833h) r5
                p020ai.r.b(r23)
                goto Ld0
            L32:
                p020ai.r.b(r23)
                java.lang.Object r3 = r0.f39465d
                Qj.h r3 = (Qj.InterfaceC1833h) r3
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.access$getTAG$cp()
                com.apple.android.music.AppleMusicApplication r9 = com.apple.android.music.AppleMusicApplication.f37873Q
                com.apple.android.music.AppleMusicApplication r9 = com.apple.android.music.AppleMusicApplication.a.c()
                J9.a r9 = r9.f37876H
                java.util.Objects.toString(r9)
                com.apple.android.music.AppleMusicApplication r9 = com.apple.android.music.AppleMusicApplication.a.c()
                J9.a r9 = r9.f37876H
                if (r9 == 0) goto L58
                com.apple.android.music.AppleMusicApplication r9 = com.apple.android.music.AppleMusicApplication.a.c()
                J9.a r9 = r9.f37876H
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.access$setPlaylistEditSession$p(r4, r9)
            L58:
                J9.a r9 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.access$getPlaylistEditSession$p(r4)
                r10 = 0
                if (r9 != 0) goto L163
                com.apple.android.music.utils.w0 r9 = r4.getLaunchMode()
                com.apple.android.music.utils.w0 r11 = com.apple.android.music.utils.EnumC4181w0.NEW_PLAYLIST
                if (r9 != r11) goto Lf8
                com.apple.android.music.mediaapi.models.MediaEntity r18 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.access$createMediaEntityToAdd(r4)
                com.apple.android.medialibrary.library.MediaLibrary r20 = com.apple.android.medialibrary.library.a.d0()
                if (r20 == 0) goto Ld6
                r1 = r20
                com.apple.android.medialibrary.library.a r1 = (com.apple.android.medialibrary.library.a) r1
                boolean r1 = r1.isReady()
                if (r1 == 0) goto Ld6
                I9.d r12 = new I9.d
                J9.a$b r13 = J9.a.b.NEW
                u3.a r14 = androidx.lifecycle.c0.a(r4)
                long r16 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.access$getParentPid$p(r4)
                r15 = 0
                r19 = 0
                r21 = 36
                r12.<init>(r13, r14, r15, r16, r18, r19, r20, r21)
                r9 = r18
                r1 = r20
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.access$setPlaylistEditSession$p(r4, r12)
                androidx.lifecycle.MutableLiveData r11 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.access$get_startEditSessionLiveData$p(r4)
                J9.a r12 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.access$getPlaylistEditSession$p(r4)
                r11.setValue(r12)
                Qj.j0 r11 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.access$get_numOfItemsInSession$p(r4)
                J9.a r12 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.access$getPlaylistEditSession$p(r4)
                if (r12 == 0) goto Lb0
                int r12 = r12.numOfItems()
                goto Lb1
            Lb0:
                r12 = r10
            Lb1:
                java.lang.Integer r13 = new java.lang.Integer
                r13.<init>(r12)
                r11.setValue(r13)
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.updateEditStateOnQueryProcessingEvent$default(r4, r10, r10, r5, r7)
                java.lang.Boolean r5 = java.lang.Boolean.TRUE
                r0.f39465d = r3
                r0.f39462a = r9
                r0.f39463b = r1
                r0.f39464c = r8
                java.lang.Object r5 = r3.emit(r5, r0)
                if (r5 != r2) goto Lce
                goto L170
            Lce:
                r5 = r3
                r3 = r9
            Ld0:
                r18 = r3
                r3 = r5
            Ld3:
                r20 = r1
                goto Ldd
            Ld6:
                r9 = r18
                r1 = r20
                r18 = r9
                goto Ld3
            Ldd:
                com.apple.android.music.model.CollectionItemView r1 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.access$getItemToAddToPlaylist$p(r4)
                if (r1 == 0) goto Le5
                if (r18 == 0) goto Le7
            Le5:
                if (r20 != 0) goto L171
            Le7:
                java.lang.Boolean r1 = java.lang.Boolean.FALSE
                r0.f39465d = r7
                r0.f39462a = r7
                r0.f39463b = r7
                r0.f39464c = r6
                java.lang.Object r0 = r3.emit(r1, r0)
                if (r0 != r2) goto L171
                goto L170
            Lf8:
                com.apple.android.music.mediaapi.models.LibraryPlaylist r7 = new com.apple.android.music.mediaapi.models.LibraryPlaylist
                long r11 = r4.getPid()
                r7.<init>(r11)
                N6.f$a r9 = new N6.f$a
                r9.<init>()
                r9.f13181f = r10
                r9.f13160r = r8
                com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r10 = new com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder
                r10.<init>()
                com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r7 = r10.forEntity(r7)
                N6.f r10 = new N6.f
                r10.<init>(r9)
                com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r7 = r7.withMediaLibraryQueryParams(r10)
                java.lang.Integer r9 = new java.lang.Integer
                r9.<init>(r6)
                java.util.Set r6 = G.b.m(r9)
                com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r6 = r7.withSources(r6)
                java.lang.Integer r7 = new java.lang.Integer
                r7.<init>(r8)
                java.util.Set r7 = G.b.m(r7)
                com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r6 = r6.withMergeStrategy(r7)
                com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r6 = r6.withQueryResults(r8)
                com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r6 = r6.build()
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r7 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
                com.apple.android.music.mediaapi.repository.MediaApiRepository r7 = r7.getInstance()
                androidx.lifecycle.H r6 = r7.queryEntity(r6)
                D0.g r7 = new D0.g
                r7.<init>(r4, r1)
                androidx.lifecycle.MediatorLiveData r1 = androidx.lifecycle.Transformations.a(r6, r7)
                Qj.g r1 = androidx.lifecycle.C2916n.a(r1)
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$g$a r4 = new com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$g$a
                r4.<init>(r3)
                r0.f39464c = r5
                java.lang.Object r0 = r1.collect(r4, r0)
                if (r0 != r2) goto L171
                goto L170
            L163:
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.populateCoversData$default(r4, r10, r8, r7)
                java.lang.Boolean r4 = java.lang.Boolean.TRUE
                r0.f39464c = r1
                java.lang.Object r0 = r3.emit(r4, r0)
                if (r0 != r2) goto L171
            L170:
                return r2
            L171:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$loadPlaylistAndSession$1", f = "PlaylistEditViewModel.kt", l = {538}, m = "invokeSuspend")
    public static final class h extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39468a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel f39469b;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$loadPlaylistAndSession$1$1", f = "PlaylistEditViewModel.kt", l = {530}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.q<com.apple.android.music.mediaapi.repository.MediaApiResponse, java.lang.Boolean, kotlin.coroutines.Continuation<? super java.lang.Boolean>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f39470a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public /* synthetic */ com.apple.android.music.mediaapi.repository.MediaApiResponse f39471b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public /* synthetic */ boolean f39472c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel f39473d;

            public a(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.h.a> r2) {
                    r0 = this;
                    r0.f39473d = r1
                    r1 = 3
                    r0.<init>(r1, r2)
                    return
            }

            @Override // p308oi.q
            public final java.lang.Object invoke(com.apple.android.music.mediaapi.repository.MediaApiResponse r2, java.lang.Boolean r3, kotlin.coroutines.Continuation<? super java.lang.Boolean> r4) {
                    r1 = this;
                    com.apple.android.music.mediaapi.repository.MediaApiResponse r2 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r2
                    java.lang.Boolean r3 = (java.lang.Boolean) r3
                    boolean r3 = r3.booleanValue()
                    kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
                    com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$h$a r0 = new com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$h$a
                    com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r1 = r1.f39473d
                    r0.<init>(r1, r4)
                    r0.f39471b = r2
                    r0.f39472c = r3
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r1 = r0.invokeSuspend(r1)
                    return r1
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                    r7 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r7.f39470a
                    com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r2 = r7.f39473d
                    r3 = 1
                    if (r1 == 0) goto L1a
                    if (r1 != r3) goto L12
                    boolean r7 = r7.f39472c
                    p020ai.r.b(r8)
                    goto Laa
                L12:
                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                    java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                    r7.<init>(r8)
                    throw r7
                L1a:
                    p020ai.r.b(r8)
                    com.apple.android.music.mediaapi.repository.MediaApiResponse r8 = r7.f39471b
                    boolean r1 = r7.f39472c
                    r4 = 0
                    r5 = 0
                    if (r8 == 0) goto L32
                    com.apple.android.music.mediaapi.models.MediaEntity[] r8 = r8.getData()
                    if (r8 == 0) goto L32
                    java.lang.Object r8 = p042bi.n.W(r5, r8)
                    com.apple.android.music.mediaapi.models.MediaEntity r8 = (com.apple.android.music.mediaapi.models.MediaEntity) r8
                    goto L33
                L32:
                    r8 = r4
                L33:
                    com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.access$setPlaylistBeingEdited$p(r2, r8)
                    com.apple.android.music.mediaapi.models.MediaEntity r8 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.access$getPlaylistBeingEdited$p(r2)
                    if (r8 == 0) goto L41
                    com.apple.android.music.mediaapi.models.internals.LibraryAttributes r8 = r8.getLibraryAttributes()
                    goto L42
                L41:
                    r8 = r4
                L42:
                    boolean r6 = r8 instanceof com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes
                    if (r6 == 0) goto L49
                    r4 = r8
                    com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r4 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r4
                L49:
                    if (r4 == 0) goto L59
                    int r8 = r4.getContainerCollaboratorStatus()
                    com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.access$setContainerCollaboratorStatus$p(r2, r8)
                    boolean r8 = r4.isCollaborative()
                    com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.access$setCollaboratedPlaylist$p(r2, r8)
                L59:
                    boolean r8 = r2.isNewPlaylist()
                    if (r8 == 0) goto L61
                L5f:
                    r5 = r3
                    goto L6e
                L61:
                    J9.a r8 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.access$getPlaylistEditSession$p(r2)
                    if (r8 == 0) goto L6e
                    boolean r8 = r8.isPlaylistVisible()
                    if (r8 != r3) goto L6e
                    goto L5f
                L6e:
                    com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.access$setInitPlaylistPublicState$p(r2, r5)
                    Qj.j0 r8 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.access$get_titleToShow$p(r2)
                    J9.a r4 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.access$getPlaylistEditSession$p(r2)
                    if (r4 == 0) goto L83
                    J6.f$a r5 = J6.f.a.PLAYLIST_NAME
                    java.lang.String r4 = r4.getPlaylistProperty(r5)
                    if (r4 != 0) goto L85
                L83:
                    java.lang.String r4 = ""
                L85:
                    r8.setValue(r4)
                    mb.a r8 = p080dc.d.a()
                    com.apple.android.music.AppleMusicApplication r4 = com.apple.android.music.AppleMusicApplication.f37873Q
                    android.content.Context r4 = com.apple.android.music.AppleMusicApplication.a.a()
                    boolean r8 = r8.g(r4)
                    if (r8 == 0) goto Lac
                    J9.a r8 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.access$getPlaylistEditSession$p(r2)
                    if (r8 == 0) goto Lbf
                    r7.f39472c = r1
                    r7.f39470a = r3
                    kotlin.Unit r7 = r8.c()
                    if (r7 != r0) goto La9
                    return r0
                La9:
                    r7 = r1
                Laa:
                    r1 = r7
                    goto Lbf
                Lac:
                    com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.access$getTAG$cp()
                    Qj.j0 r7 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.access$get_errorEventFlow$p(r2)
                    com.apple.android.medialibrary.playlist.events.b r8 = new com.apple.android.medialibrary.playlist.events.b
                    K6.a r0 = K6.a.ANTHEM_NETWORK
                    java.lang.String r3 = "client_network"
                    r8.<init>(r0, r3)
                    r7.setValue(r8)
                Lbf:
                    J9.a r7 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.access$getPlaylistEditSession$p(r2)
                    if (r7 == 0) goto Ld2
                    androidx.lifecycle.MutableLiveData r7 = r7.sessionLiveData()
                    if (r7 == 0) goto Ld2
                    androidx.lifecycle.K r8 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.access$getSessionObserver$p(r2)
                    r7.observeForever(r8)
                Ld2:
                    java.lang.Boolean r7 = java.lang.Boolean.valueOf(r1)
                    return r7
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class b<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel f39474a;

            public b(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f39474a = r1
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                    r0 = this;
                    java.lang.Boolean r1 = (java.lang.Boolean) r1
                    r1.booleanValue()
                    com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r0 = r0.f39474a
                    Qj.j0 r0 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.access$get_data$p(r0)
                    r0.setValue(r1)
                    kotlin.Unit r0 = kotlin.Unit.f62964a
                    return r0
            }
        }

        public h(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.h> r2) {
                r0 = this;
                r0.f39469b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$h r1 = new com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$h
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r0 = r0.f39469b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$h r0 = (com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.h) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                r8 = this;
                r0 = 1
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                int r2 = r8.f39468a
                if (r2 == 0) goto L15
                if (r2 != r0) goto Ld
                p020ai.r.b(r9)
                goto L4c
            Ld:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L15:
                p020ai.r.b(r9)
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r9 = r8.f39469b
                Qj.g r2 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.access$getPlaylistData(r9)
                Qj.g r3 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.access$loadEditSession(r9)
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$h$a r4 = new com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$h$a
                r5 = 0
                r4.<init>(r9, r5)
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$h$b r6 = new com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$h$b
                r6.<init>(r9)
                r8.f39468a = r0
                r9 = 2
                Qj.g[] r9 = new Qj.InterfaceC1832g[r9]
                r7 = 0
                r9[r7] = r2
                r9[r0] = r3
                Qj.h0 r0 = Qj.h0.f16116a
                Qj.g0 r2 = new Qj.g0
                r2.<init>(r4, r5)
                java.lang.Object r8 = Rj.n.a(r6, r8, r0, r2, r9)
                fi.a r9 = p129fi.a.COROUTINE_SUSPENDED
                if (r8 != r9) goto L47
                goto L49
            L47:
                kotlin.Unit r8 = kotlin.Unit.f62964a
            L49:
                if (r8 != r1) goto L4c
                return r1
            L4c:
                kotlin.Unit r8 = kotlin.Unit.f62964a
                return r8
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$motionEnabled$1", f = "PlaylistEditViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class i extends p150gi.i implements p308oi.q<java.lang.Boolean, java.lang.Boolean, kotlin.coroutines.Continuation<? super java.lang.Boolean>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ boolean f39475a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ boolean f39476b;

        @Override // p308oi.q
        public final java.lang.Object invoke(java.lang.Boolean r2, java.lang.Boolean r3, kotlin.coroutines.Continuation<? super java.lang.Boolean> r4) {
                r1 = this;
                java.lang.Boolean r2 = (java.lang.Boolean) r2
                boolean r1 = r2.booleanValue()
                java.lang.Boolean r3 = (java.lang.Boolean) r3
                boolean r2 = r3.booleanValue()
                kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$i r3 = new com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$i
                r0 = 3
                r3.<init>(r0, r4)
                r3.f39475a = r1
                r3.f39476b = r2
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r1 = r3.invokeSuspend(r1)
                return r1
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r2)
                boolean r2 = r1.f39475a
                boolean r1 = r1.f39476b
                if (r2 == 0) goto Lf
                if (r1 == 0) goto Lf
                r1 = 1
                goto L10
            Lf:
                r1 = 0
            L10:
                java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel", f = "PlaylistEditViewModel.kt", l = {1062}, m = "onEditPlaylistStateChanged")
    public static final class j extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel f39477a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public com.apple.android.music.collection.mediaapi.viewmodel.j f39478b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f39479c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel f39480d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f39481e;

        public j(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.j> r2) {
                r0 = this;
                r0.f39480d = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f39479c = r2
                int r2 = r1.f39481e
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f39481e = r2
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r2 = r1.f39480d
                r0 = 0
                java.lang.Object r1 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.access$onEditPlaylistStateChanged(r2, r0, r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$onSavePlaylist$1", f = "PlaylistEditViewModel.kt", l = {1013}, m = "invokeSuspend")
    public static final class k extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39482a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel f39483b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f39484c;

        public k(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r1, java.lang.String r2, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.k> r3) {
                r0 = this;
                r0.f39483b = r1
                r0.f39484c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$k r2 = new com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$k
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r0 = r1.f39483b
                java.lang.String r1 = r1.f39484c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$k r0 = (com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.k) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                r8 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r8.f39482a
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r2 = r8.f39483b
                r3 = 1
                if (r1 == 0) goto L17
                if (r1 != r3) goto Lf
                p020ai.r.b(r9)
                goto L45
            Lf:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L17:
                p020ai.r.b(r9)
                Qj.j0 r9 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.access$get_titleToShow$p(r2)
                java.lang.Object r9 = r9.getValue()
                java.lang.String r9 = (java.lang.String) r9
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.access$playlistTitleUpdated(r2, r9)
                java.lang.String r9 = r8.f39484c
                if (r9 == 0) goto L2e
                r2.playlistDescriptionUpdated(r9)
            L2e:
                int r9 = r2.getCoverSelected()
                r1 = r3
                java.lang.Integer r3 = new java.lang.Integer
                r3.<init>(r9)
                r8.f39482a = r1
                r6 = 2
                r7 = 0
                r4 = 0
                r5 = r8
                java.lang.Object r8 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.savePlaylist$default(r2, r3, r4, r5, r6, r7)
                if (r8 != r0) goto L45
                return r0
            L45:
                boolean r8 = r2.isEditMetaDataOnly()
                if (r8 == 0) goto L4e
                r2.endSession()
            L4e:
                kotlin.Unit r8 = kotlin.Unit.f62964a
                return r8
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$onSuggestedSongClicked$1$1", f = "PlaylistEditViewModel.kt", l = {1269, 1273}, m = "invokeSuspend")
    public static final class l extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39485a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel f39486b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f39487c;

        public l(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r1, com.apple.android.music.mediaapi.models.MediaEntity r2, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.l> r3) {
                r0 = this;
                r0.f39486b = r1
                r0.f39487c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$l r2 = new com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$l
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r0 = r1.f39486b
                com.apple.android.music.mediaapi.models.MediaEntity r1 = r1.f39487c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$l r0 = (com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.l) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                r7 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r7.f39485a
                com.apple.android.music.mediaapi.models.MediaEntity r2 = r7.f39487c
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r3 = r7.f39486b
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L20
                if (r1 == r5) goto L1c
                if (r1 != r4) goto L14
                p020ai.r.b(r8)
                goto L64
            L14:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L1c:
                p020ai.r.b(r8)
                goto L32
            L20:
                p020ai.r.b(r8)
                J9.a r8 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.access$getPlaylistEditSession$p(r3)
                if (r8 == 0) goto L32
                r7.f39485a = r5
                java.lang.Object r8 = r8.l(r2, r7)
                if (r8 != r0) goto L32
                goto L63
            L32:
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.access$getTAG$cp()
                J9.a r8 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.access$getPlaylistEditSession$p(r3)
                if (r8 == 0) goto L3e
                r8.a()
            L3e:
                Qj.j0 r8 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.access$get_anthemUpdate$p(r3)
                java.lang.String r1 = r2.getId()
                java.lang.StringBuilder r5 = new java.lang.StringBuilder
                java.lang.String r6 = "add_item:"
                r5.<init>(r6)
                r5.append(r1)
                java.lang.String r1 = r5.toString()
                r8.setValue(r1)
                Qj.i0 r8 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.access$get_suggestedSongsMetrics$p(r3)
                r7.f39485a = r4
                java.lang.Object r7 = r8.emit(r2, r7)
                if (r7 != r0) goto L64
            L63:
                return r0
            L64:
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$redo$1", f = "PlaylistEditViewModel.kt", l = {1218}, m = "invokeSuspend")
    public static final class m extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39488a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel f39489b;

        public m(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.m> r2) {
                r0 = this;
                r0.f39489b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$m r1 = new com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$m
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r0 = r0.f39489b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$m r0 = (com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.m) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f39488a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L29
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r4 = r3.f39489b
                J9.a r4 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.access$getPlaylistEditSession$p(r4)
                if (r4 == 0) goto L29
                r3.f39488a = r2
                kotlin.Unit r3 = r4.r(r3)
                if (r3 != r0) goto L29
                return r0
            L29:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$sessionObserver$1$1", f = "PlaylistEditViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class n extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel f39490a;

        public n(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.n> r2) {
                r0 = this;
                r0.f39490a = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$n r1 = new com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$n
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r0 = r0.f39490a
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$n r0 = (com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.n) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r4)
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r3 = r3.f39490a
                Qj.j0 r4 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.access$get_numOfItemsInSession$p(r3)
                J9.a r0 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.access$getPlaylistEditSession$p(r3)
                r1 = 0
                if (r0 == 0) goto L17
                int r0 = r0.numOfItems()
                goto L18
            L17:
                r0 = r1
            L18:
                java.lang.Integer r2 = new java.lang.Integer
                r2.<init>(r0)
                r4.setValue(r2)
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.access$getTAG$cp()
                J9.a r4 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.access$getPlaylistEditSession$p(r3)
                if (r4 == 0) goto L32
                int r4 = r4.numOfItems()
                java.lang.Integer r0 = new java.lang.Integer
                r0.<init>(r4)
            L32:
                r4 = 3
                r0 = 0
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.updateEditStateOnQueryProcessingEvent$default(r3, r1, r1, r4, r0)
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$sessionObserver$1$3", f = "PlaylistEditViewModel.kt", l = {378}, m = "invokeSuspend")
    public static final class o extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39491a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel f39492b;

        public o(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.o> r2) {
                r0 = this;
                r0.f39492b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$o r1 = new com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$o
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r0 = r0.f39492b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$o r0 = (com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.o) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f39491a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L29
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r4 = r3.f39492b
                J9.a r4 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.access$getPlaylistEditSession$p(r4)
                if (r4 == 0) goto L29
                r3.f39491a = r2
                kotlin.Unit r3 = r4.b()
                if (r3 != r0) goto L29
                return r0
            L29:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$setEditState$1", f = "PlaylistEditViewModel.kt", l = {463}, m = "invokeSuspend")
    public static final class p extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39493a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel f39494b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.j f39495c;

        public p(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r1, com.apple.android.music.collection.mediaapi.viewmodel.j r2, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.p> r3) {
                r0 = this;
                r0.f39494b = r1
                r0.f39495c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$p r2 = new com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$p
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r0 = r1.f39494b
                com.apple.android.music.collection.mediaapi.viewmodel.j r1 = r1.f39495c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$p r0 = (com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.p) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f39493a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L25
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                r3.f39493a = r2
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r4 = r3.f39494b
                com.apple.android.music.collection.mediaapi.viewmodel.j r1 = r3.f39495c
                java.lang.Object r3 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.access$onEditPlaylistStateChanged(r4, r1, r3)
                if (r3 != r0) goto L25
                return r0
            L25:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$shaderState$1", f = "PlaylistEditViewModel.kt", l = {155}, m = "invokeSuspend")
    public static final class q extends p150gi.i implements p308oi.r<java.lang.Boolean, java.lang.Boolean, java.lang.Boolean, kotlin.coroutines.Continuation<? super Ta.n0>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39496a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ boolean f39497b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ boolean f39498c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public /* synthetic */ boolean f39499d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel f39500e;

        public q(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.q> r2) {
                r0 = this;
                r0.f39500e = r1
                r1 = 4
                r0.<init>(r1, r2)
                return
        }

        @Override // p308oi.r
        public final java.lang.Object invoke(java.lang.Boolean r2, java.lang.Boolean r3, java.lang.Boolean r4, kotlin.coroutines.Continuation<? super Ta.n0> r5) {
                r1 = this;
                java.lang.Boolean r2 = (java.lang.Boolean) r2
                boolean r2 = r2.booleanValue()
                java.lang.Boolean r3 = (java.lang.Boolean) r3
                boolean r3 = r3.booleanValue()
                java.lang.Boolean r4 = (java.lang.Boolean) r4
                boolean r4 = r4.booleanValue()
                kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$q r0 = new com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$q
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r1 = r1.f39500e
                r0.<init>(r1, r5)
                r0.f39497b = r2
                r0.f39498c = r3
                r0.f39499d = r4
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r1 = r0.invokeSuspend(r1)
                return r1
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                r7 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r7.f39496a
                r2 = 1
                if (r1 == 0) goto L1b
                if (r1 != r2) goto L13
                boolean r0 = r7.f39499d
                boolean r1 = r7.f39498c
                boolean r3 = r7.f39497b
                p020ai.r.b(r8)
                goto L3f
            L13:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L1b:
                p020ai.r.b(r8)
                boolean r3 = r7.f39497b
                boolean r1 = r7.f39498c
                boolean r8 = r7.f39499d
                ja.B r4 = p202ja.B.f60375a
                r7.f39497b = r3
                r7.f39498c = r1
                r7.f39499d = r8
                r7.f39496a = r2
                ja.E0 r4 = p202ja.B.b()
                java.lang.Boolean r5 = java.lang.Boolean.FALSE
                O2.e$a<java.lang.Boolean> r6 = p202ja.B.f60383i
                java.lang.Object r4 = r4.e(r6, r5, r7)
                if (r4 != r0) goto L3d
                return r0
            L3d:
                r0 = r8
                r8 = r4
            L3f:
                java.lang.Boolean r8 = (java.lang.Boolean) r8
                boolean r8 = r8.booleanValue()
                int r4 = android.os.Build.VERSION.SDK_INT
                r5 = 31
                r6 = 0
                if (r4 < r5) goto L4e
                r4 = r2
                goto L4f
            L4e:
                r4 = r6
            L4f:
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r7 = r7.f39500e
                android.app.Application r7 = r7.getApp()
                android.content.Context r7 = r7.getApplicationContext()
                java.lang.String r5 = "getApplicationContext(...)"
                kotlin.jvm.internal.l.f(r7, r5)
                java.util.List<java.lang.String> r5 = Rb.I.f16989a
                android.content.Context r7 = r7.getApplicationContext()
                java.lang.String r5 = "batterymanager"
                java.lang.Object r7 = r7.getSystemService(r5)
                boolean r5 = r7 instanceof android.os.BatteryManager
                if (r5 == 0) goto L71
                android.os.BatteryManager r7 = (android.os.BatteryManager) r7
                goto L72
            L71:
                r7 = 0
            L72:
                if (r7 != 0) goto L76
            L74:
                r2 = r6
                goto L84
            L76:
                r5 = 4
                int r7 = r7.getIntProperty(r5)
                r5 = -2147483648(0xffffffff80000000, float:-0.0)
                if (r7 != r5) goto L80
                goto L74
            L80:
                r5 = 15
                if (r7 > r5) goto L74
            L84:
                if (r1 == 0) goto L98
                if (r3 == 0) goto L89
                goto L98
            L89:
                if (r4 == 0) goto L95
                if (r0 != 0) goto L95
                if (r2 != 0) goto L95
                if (r8 == 0) goto L92
                goto L95
            L92:
                Ta.n0$b r7 = Ta.n0.b.f21362a
                goto L9a
            L95:
                Ta.n0$a r7 = Ta.n0.a.f21361a
                goto L9a
            L98:
                Ta.n0$c r7 = Ta.n0.c.f21363a
            L9a:
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.access$getTAG$cp()
                java.util.Objects.toString(r7)
                return r7
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$startGeneratingLoadingMessages$1", f = "PlaylistEditViewModel.kt", l = {1447, 1451}, m = "invokeSuspend")
    public static final class r extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39501a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel f39502b;

        public r(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.r> r2) {
                r0 = this;
                r0.f39502b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$r r1 = new com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$r
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r0 = r0.f39502b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$r r0 = (com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.r) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                r7 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r7.f39501a
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r2 = r7.f39502b
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L1e
                if (r1 == r4) goto L1a
                if (r1 != r3) goto L12
                p020ai.r.b(r8)
                goto L57
            L12:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L1a:
                p020ai.r.b(r8)
                goto L37
            L1e:
                p020ai.r.b(r8)
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.access$getTAG$cp()
                r8 = 0
                java.lang.String r8 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.access$getGenerationLoadingMessage(r2, r8)
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.access$setGenerationLoadingMessage(r2, r8)
                r7.f39501a = r4
                r5 = 3000(0xbb8, double:1.482E-320)
                java.lang.Object r8 = Nj.S.b(r5, r7)
                if (r8 != r0) goto L37
                goto L56
            L37:
                java.lang.String r8 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.access$getGenerationLoadingMessage(r2, r4)
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.access$setGenerationLoadingMessage(r2, r8)
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.access$getTAG$cp()
                Qj.x0 r8 = r2.getGenerationMessage()
                java.lang.Object r8 = r8.getValue()
                java.util.Objects.toString(r8)
                r7.f39501a = r3
                r4 = 7000(0x1b58, double:3.4585E-320)
                java.lang.Object r7 = Nj.S.b(r4, r7)
                if (r7 != r0) goto L57
            L56:
                return r0
            L57:
                java.lang.String r7 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.access$getGenerationLoadingMessage(r2, r3)
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.access$setGenerationLoadingMessage(r2, r7)
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.access$getTAG$cp()
                Qj.x0 r7 = r2.getGenerationMessage()
                java.lang.Object r7 = r7.getValue()
                java.util.Objects.toString(r7)
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$undo$1", f = "PlaylistEditViewModel.kt", l = {1227}, m = "invokeSuspend")
    public static final class s extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39503a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel f39504b;

        public s(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.s> r2) {
                r0 = this;
                r0.f39504b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$s r1 = new com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$s
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r0 = r0.f39504b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$s r0 = (com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.s) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f39503a
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r2 = r4.f39504b
                r3 = 1
                if (r1 == 0) goto L17
                if (r1 != r3) goto Lf
                p020ai.r.b(r5)
                goto L29
            Lf:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L17:
                p020ai.r.b(r5)
                J9.a r5 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.access$getPlaylistEditSession$p(r2)
                if (r5 == 0) goto L29
                r4.f39503a = r3
                kotlin.Unit r4 = r5.u(r4)
                if (r4 != r0) goto L29
                return r0
            L29:
                Qj.j0 r4 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.access$get_safetyMessage$p(r2)
                r5 = 0
                r4.setValue(r5)
                Qj.j0 r4 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.access$get_rationaleState$p(r2)
                r4.setValue(r5)
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    static {
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$a r0 = new com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$a
            r0.<init>()
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.Companion = r0
            return
    }

    public PlaylistEditViewModel(android.app.Application r14, androidx.lifecycle.SavedStateHandle r15) {
            r13 = this;
            r0 = 1
            r1 = 0
            r2 = 3
            java.lang.String r3 = "app"
            kotlin.jvm.internal.l.g(r14, r3)
            java.lang.String r3 = "savedStateHandle"
            kotlin.jvm.internal.l.g(r15, r3)
            r13.<init>(r14)
            r13.app = r14
            ai.t r3 = p202ja.C5107c.f60728X
            java.lang.Object r3 = r3.getValue()
            Qj.x0 r3 = (Qj.x0) r3
            r13.increaseContrast = r3
            ja.u0 r4 = p202ja.C5143u0.f60961a
            r4.getClass()
            Qj.b0 r4 = p202ja.C5143u0.l()
            r13.appMotionEnabled = r4
            Qj.b0 r5 = p202ja.C5143u0.k()
            r13.reduceMotionEnabled = r5
            android.content.Context r14 = r14.getApplicationContext()
            java.lang.String r6 = "getApplicationContext(...)"
            kotlin.jvm.internal.l.f(r14, r6)
            java.util.List<java.lang.String> r6 = Rb.I.f16989a
            android.content.Context r14 = r14.getApplicationContext()
            Rb.G r6 = new Rb.G
            r7 = 0
            r6.<init>(r14, r7)
            Qj.b r6 = com.apple.android.music.library3.Q0.h(r6)
            Rb.H r8 = new Rb.H
            r8.<init>(r14, r7)
            Qj.y r14 = new Qj.y
            r14.<init>(r6, r8)
            r6 = -1
            Qj.g r14 = com.apple.android.music.library3.Q0.g(r14, r6)
            r13.systemMotionEnabledFlow = r14
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$i r8 = new com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$i
            r8.<init>(r2, r7)
            Qj.f0 r9 = new Qj.f0
            r9.<init>(r4, r14, r8)
            u3.a r14 = androidx.lifecycle.c0.a(r13)
            E5.c r4 = Qj.u0.a.f16218a
            java.lang.Boolean r8 = java.lang.Boolean.TRUE
            Qj.l0 r14 = com.apple.android.music.library3.Q0.E(r9, r14, r4, r8)
            r13.motionEnabled = r14
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$q r8 = new com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$q
            r8.<init>(r13, r7)
            Qj.g[] r9 = new Qj.InterfaceC1832g[r2]
            r9[r1] = r3
            r9[r0] = r14
            r14 = 2
            r9[r14] = r5
            Qj.d0 r14 = new Qj.d0
            r14.<init>(r9, r8)
            u3.a r3 = androidx.lifecycle.c0.a(r13)
            Ta.n0$c r5 = Ta.n0.c.f21363a
            Qj.l0 r14 = com.apple.android.music.library3.Q0.E(r14, r3, r4, r5)
            r13.shaderState = r14
            java.lang.String r3 = ""
            z0.C0 r5 = C4.f.h(r3)
            r13.firstTrackArtwork = r5
            long r8 = V0.C2558y.f23304b
            r10 = 1058642330(0x3f19999a, float:0.6)
            long r8 = V0.C2558y.b(r8, r10)
            r13.initialBackgroundColor = r8
            V0.y r10 = new V0.y
            r10.<init>(r8)
            Qj.y0 r10 = Qj.z0.a(r10)
            r13._firstTrackColor = r10
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$d r11 = new com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$d
            r11.<init>(r2, r7)
            Qj.f0 r12 = new Qj.f0
            r12.<init>(r10, r14, r11)
            u3.a r14 = androidx.lifecycle.c0.a(r13)
            V0.y r10 = new V0.y
            r10.<init>(r8)
            Qj.l0 r14 = com.apple.android.music.library3.Q0.E(r12, r14, r4, r10)
            r13.firstTrackColor = r14
            Qj.y0 r14 = Qj.z0.a(r7)
            r13._artworkCovers = r14
            Qj.l0 r14 = com.apple.android.music.library3.Q0.f(r14)
            r13.artworkCovers = r14
            Qj.y0 r14 = Qj.z0.a(r3)
            r13._titleToShow = r14
            Qj.l0 r14 = com.apple.android.music.library3.Q0.f(r14)
            r13.titleToShow = r14
            com.apple.android.music.utils.w0 r14 = com.apple.android.music.utils.EnumC4181w0.NEW_PLAYLIST
            r13.launchMode = r14
            androidx.lifecycle.MutableLiveData r4 = new androidx.lifecycle.MutableLiveData
            r4.<init>()
            r13._startEditSessionLiveData = r4
            androidx.lifecycle.MutableLiveData r4 = new androidx.lifecycle.MutableLiveData
            r4.<init>()
            r13._endEditSessionLiveData = r4
            Qj.y0 r4 = Qj.z0.a(r7)
            r13._errorEventFlow = r4
            Qj.l0 r4 = com.apple.android.music.library3.Q0.f(r4)
            r13.errorEventFlow = r4
            Qj.y0 r4 = Qj.z0.a(r7)
            r13._safetyMessage = r4
            Qj.l0 r4 = com.apple.android.music.library3.Q0.f(r4)
            r13.safetyMessage = r4
            bi.x r4 = p042bi.x.f36258a
            r13.coversColors = r4
            n7.a$d r4 = n7.a.d.NONE
            r13.initState = r4
            r13.currentGeneratedArtRecipeId = r6
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r13.indicesSelectedForDeletion = r4
            androidx.lifecycle.MutableLiveData r4 = new androidx.lifecycle.MutableLiveData
            r4.<init>()
            r13.liveImageUrls = r4
            java.util.List<java.lang.Integer> r4 = r13.indicesSelectedForDeletion
            int r4 = r4.size()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            Qj.y0 r4 = Qj.z0.a(r4)
            r13.numTrackSelectedForDeletion = r4
            boolean r4 = r13.initPlaylistPublicState
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            z0.C0 r4 = C4.f.h(r4)
            r13.playlistPublicSwitchState = r4
            java.lang.Integer r4 = java.lang.Integer.valueOf(r1)
            Qj.y0 r4 = Qj.z0.a(r4)
            r13._numOfItemsInSession = r4
            Qj.l0 r4 = com.apple.android.music.library3.Q0.f(r4)
            r13.numOfItemsInSession = r4
            Qj.y0 r4 = Qj.z0.a(r3)
            r13._anthemUpdate = r4
            Qj.l0 r4 = com.apple.android.music.library3.Q0.f(r4)
            r13.anthemUpdate = r4
            K9.a r4 = K9.a.QUERY
            Qj.y0 r4 = Qj.z0.a(r4)
            r13._anthemAction = r4
            B6.a r4 = B6.a.Undefined
            int r4 = r4.a()
            r13.containerCollaboratorStatus = r4
            com.apple.android.music.collection.mediaapi.viewmodel.j r4 = com.apple.android.music.collection.mediaapi.viewmodel.j.LOADED
            Qj.y0 r4 = Qj.z0.a(r4)
            r13._editState = r4
            Qj.l0 r4 = com.apple.android.music.library3.Q0.f(r4)
            r13.editState = r4
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
            Qj.y0 r4 = Qj.z0.a(r4)
            r13._typingSpeed = r4
            Qj.l0 r4 = com.apple.android.music.library3.Q0.f(r4)
            r13.typingSpeed = r4
            Qj.y0 r4 = Qj.z0.a(r7)
            r13._rationaleState = r4
            Qj.l0 r4 = com.apple.android.music.library3.Q0.f(r4)
            r13.rationaleState = r4
            Qj.y0 r4 = Qj.z0.a(r3)
            r13._generationMessage = r4
            Qj.l0 r4 = com.apple.android.music.library3.Q0.f(r4)
            r13.generationMessage = r4
            Ua.e r4 = Ua.EnumC2454e.FULL
            Qj.y0 r4 = Qj.z0.a(r4)
            r13._cpuLoadState = r4
            Qj.l0 r4 = com.apple.android.music.library3.Q0.f(r4)
            r13.cpuLoadState = r4
            z0.C0 r4 = C4.f.h(r7)
            r13.loadingText = r4
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r13.anthemSuggestions = r4
            M0.q r4 = new M0.q
            r4.<init>()
            r13.ideasList = r4
            Qj.y0 r4 = Qj.z0.a(r7)
            r13._queryEventForMetrics = r4
            Qj.l0 r4 = com.apple.android.music.library3.Q0.f(r4)
            r13.queryEventForMetrics = r4
            r4 = 6
            Qj.o0 r0 = Qj.q0.b(r0, r1, r7, r4)
            r13._suggestedSongsMetrics = r0
            Qj.k0 r0 = com.apple.android.music.library3.Q0.e(r0)
            r13.suggestedSongsMetrics = r0
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            Qj.y0 r0 = Qj.z0.a(r0)
            r13._data = r0
            Qj.l0 r0 = com.apple.android.music.library3.Q0.f(r0)
            r13.data = r0
            com.apple.android.music.collection.mediaapi.viewmodel.n r0 = new com.apple.android.music.collection.mediaapi.viewmodel.n
            r0.<init>(r13, r1)
            r13.sessionObserver = r0
            java.lang.String r0 = "intent_key_edit_playlist_item_id"
            java.lang.Object r0 = r15.a(r0)
            java.lang.Long r0 = (java.lang.Long) r0
            r8 = 0
            if (r0 == 0) goto L1fe
            long r10 = r0.longValue()
            goto L1ff
        L1fe:
            r10 = r8
        L1ff:
            r13.pid = r10
            java.lang.String r0 = "pl_edit_launchMode"
            java.lang.Object r0 = r15.a(r0)
            com.apple.android.music.utils.w0 r0 = (com.apple.android.music.utils.EnumC4181w0) r0
            if (r0 != 0) goto L20c
            goto L20d
        L20c:
            r14 = r0
        L20d:
            r13.launchMode = r14
            java.lang.String r14 = "artwork_url"
            java.lang.Object r14 = r15.a(r14)
            java.lang.String r14 = (java.lang.String) r14
            r13.playlistImageUrl = r14
            java.lang.String r14 = "artworks_url"
            java.lang.Object r14 = r15.a(r14)
            java.lang.String[] r14 = (java.lang.String[]) r14
            if (r14 == 0) goto L227
            java.util.List r7 = p042bi.n.m0(r14)
        L227:
            r13.playlistImageUrls = r7
            java.lang.String r14 = "intent_key_new_playlist_parent_pid"
            java.lang.Object r14 = r15.a(r14)
            java.lang.Long r14 = (java.lang.Long) r14
            if (r14 == 0) goto L237
            long r8 = r14.longValue()
        L237:
            r13.parentPid = r8
            java.lang.String r14 = "intent_key_is_editing_collaboration_playlist"
            java.lang.Object r14 = r15.a(r14)
            java.lang.Boolean r14 = (java.lang.Boolean) r14
            if (r14 == 0) goto L248
            boolean r14 = r14.booleanValue()
            goto L249
        L248:
            r14 = r1
        L249:
            r13.isCollaboratedPlaylist = r14
            java.lang.String r14 = "intent_key_add_item_to_playlist_in_mode"
            java.lang.Object r14 = r15.a(r14)
            java.lang.Boolean r14 = (java.lang.Boolean) r14
            if (r14 == 0) goto L25a
            boolean r14 = r14.booleanValue()
            goto L25b
        L25a:
            r14 = r1
        L25b:
            r13.isAddItemToPlaylist = r14
            java.lang.String r14 = "intent_key_add_item_to_playlist"
            java.lang.Object r14 = r15.a(r14)
            com.apple.android.music.model.CollectionItemView r14 = (com.apple.android.music.model.CollectionItemView) r14
            r13.itemToAddToPlaylist = r14
            java.lang.String r14 = "intent_key_edit_title"
            java.lang.Object r14 = r15.a(r14)
            java.lang.Boolean r14 = (java.lang.Boolean) r14
            if (r14 == 0) goto L275
            boolean r1 = r14.booleanValue()
        L275:
            r13.isEditMetaDataOnly = r1
            java.lang.String r14 = "artwork_background_color"
            java.lang.Object r14 = r15.a(r14)
            java.lang.String r14 = (java.lang.String) r14
            if (r14 != 0) goto L282
            goto L283
        L282:
            r3 = r14
        L283:
            r5.setValue(r3)
            r13.loadPlaylistAndSession()
            F5.j r14 = new F5.j
            r14.<init>(r13, r2)
            ai.t r14 = p020ai.l.b(r14)
            r13.hidePublicSwitch$delegate = r14
            return
    }

    public static /* synthetic */ boolean a(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r0) {
            boolean r0 = onEditPlaylistStateChanged$lambda$10(r0)
            return r0
    }

    public static final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity access$createMediaEntityToAdd(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r0) {
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.createMediaEntityToAdd()
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getGenerationLoadingMessage(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r0, int r1) {
            java.lang.String r0 = r0.getGenerationLoadingMessage(r1)
            return r0
    }

    public static final /* synthetic */ com.apple.android.music.model.CollectionItemView access$getItemToAddToPlaylist$p(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r0) {
            com.apple.android.music.model.CollectionItemView r0 = r0.itemToAddToPlaylist
            return r0
    }

    public static final /* synthetic */ long access$getParentPid$p(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r2) {
            long r0 = r2.parentPid
            return r0
    }

    public static final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity access$getPlaylistBeingEdited$p(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r0) {
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.playlistBeingEdited
            return r0
    }

    public static final /* synthetic */ Qj.InterfaceC1832g access$getPlaylistData(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r0) {
            Qj.g r0 = r0.getPlaylistData()
            return r0
    }

    public static final /* synthetic */ J9.a access$getPlaylistEditSession$p(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r0) {
            J9.a r0 = r0.playlistEditSession
            return r0
    }

    public static final /* synthetic */ androidx.lifecycle.K access$getSessionObserver$p(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r0) {
            androidx.lifecycle.K<com.apple.android.medialibrary.playlist.events.f> r0 = r0.sessionObserver
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.TAG
            return r0
    }

    public static final /* synthetic */ Qj.j0 access$get_anthemAction$p(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r0) {
            Qj.j0<K9.a> r0 = r0._anthemAction
            return r0
    }

    public static final /* synthetic */ Qj.j0 access$get_anthemUpdate$p(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r0) {
            Qj.j0<java.lang.String> r0 = r0._anthemUpdate
            return r0
    }

    public static final /* synthetic */ Qj.j0 access$get_data$p(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r0) {
            Qj.j0<java.lang.Boolean> r0 = r0._data
            return r0
    }

    public static final /* synthetic */ Qj.j0 access$get_errorEventFlow$p(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r0) {
            Qj.j0<com.apple.android.medialibrary.playlist.events.b> r0 = r0._errorEventFlow
            return r0
    }

    public static final /* synthetic */ Qj.j0 access$get_numOfItemsInSession$p(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r0) {
            Qj.j0<java.lang.Integer> r0 = r0._numOfItemsInSession
            return r0
    }

    public static final /* synthetic */ Qj.j0 access$get_rationaleState$p(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r0) {
            Qj.j0<java.lang.String> r0 = r0._rationaleState
            return r0
    }

    public static final /* synthetic */ Qj.j0 access$get_safetyMessage$p(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r0) {
            Qj.j0<K6.b> r0 = r0._safetyMessage
            return r0
    }

    public static final /* synthetic */ androidx.lifecycle.MutableLiveData access$get_startEditSessionLiveData$p(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r0) {
            androidx.lifecycle.MutableLiveData<J9.a> r0 = r0._startEditSessionLiveData
            return r0
    }

    public static final /* synthetic */ Qj.i0 access$get_suggestedSongsMetrics$p(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r0) {
            Qj.i0<com.apple.android.music.mediaapi.models.MediaEntity> r0 = r0._suggestedSongsMetrics
            return r0
    }

    public static final /* synthetic */ Qj.j0 access$get_titleToShow$p(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r0) {
            Qj.j0<java.lang.String> r0 = r0._titleToShow
            return r0
    }

    public static final /* synthetic */ Qj.InterfaceC1832g access$loadEditSession(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r0) {
            Qj.g r0 = r0.loadEditSession()
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$onEditPlaylistStateChanged(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r0, com.apple.android.music.collection.mediaapi.viewmodel.j r1, kotlin.coroutines.Continuation r2) {
            java.lang.Object r0 = r0.onEditPlaylistStateChanged(r1, r2)
            return r0
    }

    public static final /* synthetic */ void access$playlistTitleUpdated(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r0, java.lang.String r1) {
            r0.playlistTitleUpdated(r1)
            return
    }

    public static final /* synthetic */ void access$setCollaboratedPlaylist$p(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r0, boolean r1) {
            r0.isCollaboratedPlaylist = r1
            return
    }

    public static final /* synthetic */ void access$setContainerCollaboratorStatus$p(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r0, int r1) {
            r0.containerCollaboratorStatus = r1
            return
    }

    public static final /* synthetic */ void access$setGenerationLoadingMessage(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r0, java.lang.String r1) {
            r0.setGenerationLoadingMessage(r1)
            return
    }

    public static final /* synthetic */ void access$setInitPlaylistPublicState$p(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r0, boolean r1) {
            r0.initPlaylistPublicState = r1
            return
    }

    public static final /* synthetic */ void access$setPlaylistBeingEdited$p(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r0, com.apple.android.music.mediaapi.models.MediaEntity r1) {
            r0.playlistBeingEdited = r1
            return
    }

    public static final /* synthetic */ void access$setPlaylistEditSession$p(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r0, J9.a r1) {
            r0.playlistEditSession = r1
            return
    }

    public static /* synthetic */ kotlin.Unit b(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r0, G9.c r1, int r2) {
            kotlin.Unit r0 = sessionObserver$lambda$2$lambda$1$lambda$0(r0, r1, r2)
            return r0
    }

    public static /* synthetic */ boolean c(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r0) {
            boolean r0 = hidePublicSwitch_delegate$lambda$13(r0)
            return r0
    }

    private final com.apple.android.music.mediaapi.models.MediaEntity createMediaEntityToAdd() {
            r5 = this;
            com.apple.android.music.model.CollectionItemView r0 = r5.itemToAddToPlaylist
            r1 = 0
            if (r0 == 0) goto L33
            com.apple.android.music.mediaapi.models.MediaEntity r0 = C9.C1012e.i(r0)     // Catch: java.lang.RuntimeException -> L14
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r2 = r0.getLibraryAttributes()     // Catch: java.lang.RuntimeException -> L14
            boolean r3 = r2 instanceof com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes     // Catch: java.lang.RuntimeException -> L14
            if (r3 == 0) goto L16
            com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes r2 = (com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes) r2     // Catch: java.lang.RuntimeException -> L14
            goto L17
        L14:
            r5 = move-exception
            goto L30
        L16:
            r2 = r1
        L17:
            if (r2 == 0) goto L2f
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r3 = r0.getLibraryAttributes()     // Catch: java.lang.RuntimeException -> L14
            if (r3 == 0) goto L2b
            boolean r3 = r3.getInMyLibrary()     // Catch: java.lang.RuntimeException -> L14
            r4 = 1
            if (r3 != r4) goto L2b
            boolean r5 = r5.isAddItemToPlaylist     // Catch: java.lang.RuntimeException -> L14
            if (r5 == 0) goto L2b
            goto L2c
        L2b:
            r4 = 0
        L2c:
            r2.setStrictLibraryInstance(r4)     // Catch: java.lang.RuntimeException -> L14
        L2f:
            return r0
        L30:
            r5.getStackTrace()
        L33:
            return r1
    }

    public static /* synthetic */ kotlin.Unit d(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r0, K9.a r1, java.lang.String r2) {
            kotlin.Unit r0 = getQuickActionData$lambda$4(r0, r1, r2)
            return r0
    }

    public static /* synthetic */ void doAnthemQuery$default(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r6, java.lang.String r7, java.lang.String r8, K9.a r9, java.lang.Integer r10, p308oi.a r11, int r12, java.lang.Object r13) {
            r13 = r12 & 4
            if (r13 == 0) goto L6
            K9.a r9 = K9.a.QUERY
        L6:
            r3 = r9
            r9 = r12 & 8
            r13 = 0
            if (r9 == 0) goto Le
            r4 = r13
            goto Lf
        Le:
            r4 = r10
        Lf:
            r9 = r12 & 16
            if (r9 == 0) goto L18
            r5 = r13
        L14:
            r0 = r6
            r1 = r7
            r2 = r8
            goto L1a
        L18:
            r5 = r11
            goto L14
        L1a:
            r0.doAnthemQuery(r1, r2, r3, r4, r5)
            return
    }

    public static /* synthetic */ void e(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r0, com.apple.android.medialibrary.playlist.events.f r1) {
            sessionObserver$lambda$2(r0, r1)
            return
    }

    private final int getCoverPositionForRecipeId(int r5) {
            r4 = this;
            Qj.x0<java.util.List<n7.a$a>> r4 = r4.artworkCovers
            java.lang.Object r4 = r4.getValue()
            java.util.List r4 = (java.util.List) r4
            r0 = 0
            if (r4 == 0) goto L26
            r1 = r4
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
        L12:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L24
            java.lang.Object r2 = r1.next()
            r3 = r2
            n7.a$a r3 = (p277n7.a.C0776a) r3
            int r3 = r3.f65765b
            if (r3 != r5) goto L12
            r0 = r2
        L24:
            n7.a$a r0 = (p277n7.a.C0776a) r0
        L26:
            if (r0 != 0) goto L2a
            r4 = 0
            return r4
        L2a:
            int r4 = r4.indexOf(r0)
            return r4
    }

    private final com.apple.android.music.mediaapi.models.Playlist getExistingPlaylist() {
            r1 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r1.playlistBeingEdited
            boolean r0 = r1 instanceof com.apple.android.music.mediaapi.models.Playlist
            if (r0 == 0) goto L9
            com.apple.android.music.mediaapi.models.Playlist r1 = (com.apple.android.music.mediaapi.models.Playlist) r1
            return r1
        L9:
            r1 = 0
            return r1
    }

    private final java.lang.String getGenerationLoadingMessage(int r4) {
            r3 = this;
            android.app.Application r3 = r3.app
            android.content.Context r3 = r3.getApplicationContext()
            if (r4 == 0) goto L8b
            r0 = 1
            if (r4 == r0) goto L4d
            r0 = 2
            if (r4 == r0) goto Lf
            goto L8b
        Lf:
            android.content.res.Resources r3 = r3.getResources()
            r4 = 2132018740(0x7f140634, float:1.9675795E38)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r0 = 2132018739(0x7f140633, float:1.9675793E38)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1 = 2132018735(0x7f14062f, float:1.9675785E38)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r2 = 2132018734(0x7f14062e, float:1.9675783E38)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Integer[] r4 = new java.lang.Integer[]{r4, r0, r1, r2}
            java.util.List r4 = p042bi.o.t(r4)
            java.util.Collection r4 = (java.util.Collection) r4
            si.c$a r0 = p387si.c.f75702a
            java.lang.Object r4 = p042bi.v.w0(r4, r0)
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            java.lang.String r3 = r3.getString(r4)
            kotlin.jvm.internal.l.d(r3)
            return r3
        L4d:
            android.content.res.Resources r3 = r3.getResources()
            r4 = 2132018737(0x7f140631, float:1.967579E38)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r0 = 2132018738(0x7f140632, float:1.9675791E38)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1 = 2132018741(0x7f140635, float:1.9675797E38)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r2 = 2132018736(0x7f140630, float:1.9675787E38)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Integer[] r4 = new java.lang.Integer[]{r4, r0, r1, r2}
            java.util.List r4 = p042bi.o.t(r4)
            java.util.Collection r4 = (java.util.Collection) r4
            si.c$a r0 = p387si.c.f75702a
            java.lang.Object r4 = p042bi.v.w0(r4, r0)
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            java.lang.String r3 = r3.getString(r4)
            kotlin.jvm.internal.l.d(r3)
            return r3
        L8b:
            java.lang.String r3 = ""
            return r3
    }

    private final Qj.InterfaceC1832g<com.apple.android.music.mediaapi.repository.MediaApiResponse> getPlaylistData() {
            r4 = this;
            long r0 = r4.pid
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L16
            androidx.lifecycle.MutableLiveData r4 = new androidx.lifecycle.MutableLiveData
            r4.<init>()
            r0 = 0
            r4.setValue(r0)
            Qj.g r4 = androidx.lifecycle.C2916n.a(r4)
            return r4
        L16:
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r0 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
            com.apple.android.music.mediaapi.repository.MediaApiRepository r0 = r0.getInstance()
            long r1 = r4.pid
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r4 = r4.getQueryCommand(r1)
            androidx.lifecycle.H r4 = r0.queryEntity(r4)
            Qj.g r4 = androidx.lifecycle.C2916n.a(r4)
            return r4
    }

    private final long getPlaylistPersistentId() {
            r2 = this;
            long r0 = r2.pid
            return r0
    }

    private final com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd getQueryCommand(long r2) {
            r1 = this;
            com.apple.android.music.mediaapi.models.LibraryPlaylist r1 = new com.apple.android.music.mediaapi.models.LibraryPlaylist
            r1.<init>(r2)
            com.apple.android.music.mediaapi.models.Type r2 = com.apple.android.music.mediaapi.models.Type.PLAYLISTS
            java.lang.String r2 = r2.getType()
            r1.setType(r2)
            N6.f$a r2 = new N6.f$a
            r2.<init>()
            r3 = 1
            r2.f13181f = r3
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r0 = new com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder
            r0.<init>()
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r1 = r0.forEntity(r1)
            N6.f r0 = new N6.f
            r0.<init>(r2)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r1 = r1.withMediaLibraryQueryParams(r0)
            r2 = 2
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.util.Set r2 = G.b.m(r2)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r1 = r1.withSources(r2)
            r2 = 0
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r1 = r1.withQueryResults(r2)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r1 = r1.withQueryOnlyEntityMetadata(r3)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r1 = r1.build()
            return r1
    }

    private static final kotlin.Unit getQuickActionData$lambda$4(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r9, K9.a r10, java.lang.String r11) {
            java.lang.String r0 = "action"
            kotlin.jvm.internal.l.g(r10, r0)
            java.lang.String r0 = "displayString"
            kotlin.jvm.internal.l.g(r11, r0)
            r7 = 24
            r8 = 0
            r2 = 0
            r5 = 0
            r6 = 0
            r1 = r9
            r4 = r10
            r3 = r11
            doAnthemQuery$default(r1, r2, r3, r4, r5, r6, r7, r8)
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
    }

    public static /* synthetic */ androidx.lifecycle.H getSuggestedSongs$default(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r0, boolean r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto L5
            r1 = 0
        L5:
            androidx.lifecycle.H r0 = r0.getSuggestedSongs(r1)
            return r0
    }

    private static final boolean hidePublicSwitch_delegate$lambda$13(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r2) {
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r2.playlistBeingEdited
            r0 = 0
            if (r2 == 0) goto La
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r2 = r2.getLibraryAttributes()
            goto Lb
        La:
            r2 = r0
        Lb:
            boolean r1 = r2 instanceof com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes
            if (r1 == 0) goto L12
            r0 = r2
            com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r0 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r0
        L12:
            boolean r2 = p202ja.T0.a()
            r1 = 1
            if (r2 == 0) goto L3c
            boolean r2 = p202ja.T0.d()
            if (r2 == 0) goto L3c
            if (r0 == 0) goto L28
            boolean r2 = r0.isSmart()
            if (r2 != r1) goto L28
            goto L3c
        L28:
            if (r0 == 0) goto L31
            boolean r2 = r0.isSmartGenius()
            if (r2 != r1) goto L31
            goto L3c
        L31:
            if (r0 == 0) goto L3a
            boolean r2 = r0.isOwner()
            if (r2 != 0) goto L3a
            goto L3c
        L3a:
            r2 = 0
            return r2
        L3c:
            return r1
    }

    private final Qj.InterfaceC1832g<java.lang.Boolean> loadEditSession() {
            r2 = this;
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$g r0 = new com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$g
            r1 = 0
            r0.<init>(r2, r1)
            Qj.m0 r2 = new Qj.m0
            r2.<init>(r0)
            return r2
    }

    private final void loadPlaylistAndSession() {
            r3 = this;
            u3.a r0 = androidx.lifecycle.c0.a(r3)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$h r1 = new com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$h
            r2 = 0
            r1.<init>(r3, r2)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
            return
    }

    private final java.lang.Object onEditPlaylistStateChanged(com.apple.android.music.collection.mediaapi.viewmodel.j r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
            r5 = this;
            boolean r0 = r7 instanceof com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.j
            if (r0 == 0) goto L13
            r0 = r7
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$j r0 = (com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.j) r0
            int r1 = r0.f39481e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f39481e = r1
            goto L18
        L13:
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$j r0 = new com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$j
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.f39479c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f39481e
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            com.apple.android.music.collection.mediaapi.viewmodel.j r6 = r0.f39478b
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r5 = r0.f39477a
            p020ai.r.b(r7)
            goto L51
        L2b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L33:
            p020ai.r.b(r7)
            java.util.Objects.toString(r6)
            r5.resetGenerationLoadingMessage()
            Ta.s r7 = Ta.C2393s.f21386a
            Sb.w1 r2 = new Sb.w1
            r4 = 3
            r2.<init>(r5, r4)
            r0.f39477a = r5
            r0.f39478b = r6
            r0.f39481e = r3
            java.lang.Object r7 = r7.m(r6, r2, r0)
            if (r7 != r1) goto L51
            return r1
        L51:
            int[] r7 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.b.f39447b
            int r6 = r6.ordinal()
            r6 = r7[r6]
            if (r6 == r3) goto L71
            r7 = 0
            r0 = 2
            r1 = 0
            if (r6 == r0) goto L68
            r0 = 3
            if (r6 == r0) goto L64
            goto L74
        L64:
            updateEditStateOnQueryProcessingEvent$default(r5, r1, r1, r0, r7)
            goto L74
        L68:
            java.util.HashMap<java.lang.String, java.lang.String> r6 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.f38862f
            com.apple.android.music.metrics.c.i(r5, r6)
            updateEditStateOnQueryProcessingEvent$default(r5, r1, r1, r0, r7)
            goto L74
        L71:
            r5.startGeneratingLoadingMessages()
        L74:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }

    private static final boolean onEditPlaylistStateChanged$lambda$10(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r0) {
            Qj.x0<Ta.n0> r0 = r0.shaderState
            java.lang.Object r0 = r0.getValue()
            Ta.n0 r0 = (Ta.n0) r0
            r0.getClass()
            boolean r0 = r0 instanceof Ta.n0.b
            return r0
    }

    private final void playlistTitleUpdated(java.lang.String r1) {
            r0 = this;
            Qj.j0<java.lang.String> r0 = r0._titleToShow
            r0.setValue(r1)
            return
    }

    public static /* synthetic */ void populateCoversData$default(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r0, boolean r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto L5
            r1 = 0
        L5:
            r0.populateCoversData(r1)
            return
    }

    private final void resetGenerationLoadingMessage() {
            r2 = this;
            Nj.r0 r0 = r2.generationMessageJob
            r1 = 0
            if (r0 == 0) goto L8
            r0.a(r1)
        L8:
            r2.generationMessageJob = r1
            java.lang.String r0 = ""
            r2.setGenerationLoadingMessage(r0)
            return
    }

    private final void saveDescriptionToPlaylistSession() {
            r2 = this;
            java.lang.String r0 = r2.newDescription
            if (r0 == 0) goto L16
            int r0 = r0.length()
            if (r0 != 0) goto Lb
            goto L16
        Lb:
            J9.a r0 = r2.playlistEditSession
            if (r0 == 0) goto L16
            J6.f$a r1 = J6.f.a.PLAYLIST_DESCRIPTION
            java.lang.String r2 = r2.newDescription
            r0.setPlaylistProperty(r1, r2)
        L16:
            return
    }

    public static /* synthetic */ java.lang.Object savePlaylist$default(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r0, java.lang.Integer r1, boolean r2, kotlin.coroutines.Continuation r3, int r4, java.lang.Object r5) {
            r5 = r4 & 1
            if (r5 == 0) goto L5
            r1 = 0
        L5:
            r4 = r4 & 2
            if (r4 == 0) goto La
            r2 = 1
        La:
            java.lang.Object r0 = r0.savePlaylist(r1, r2, r3)
            return r0
    }

    private final void savePlaylistExpression(p277n7.a.C0776a r11) {
            r10 = this;
            int r0 = r11.f65765b
            n7.a$b r1 = n7.a.b.EXPRESSION_1
            int r1 = r1.a()
            r2 = 0
            if (r0 < r1) goto L6a
            n7.a r0 = p277n7.a.f65763a
            java.util.List<java.lang.String> r1 = r10.coversColors
            r0.getClass()
            java.lang.String r0 = "adapterColors"
            kotlin.jvm.internal.l.g(r1, r0)
            com.apple.android.music.model.CoverArtworkRecipe r3 = new com.apple.android.music.model.CoverArtworkRecipe
            int r0 = r11.f65765b
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
            com.apple.android.music.model.ColorInfo r6 = new com.apple.android.music.model.ColorInfo
            r0 = 0
            java.lang.Object r0 = r1.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            r4 = 1
            java.lang.String r0 = Gj.B.m0(r4, r0)
            java.lang.Object r7 = r1.get(r4)
            java.lang.String r7 = (java.lang.String) r7
            java.lang.String r7 = Gj.B.m0(r4, r7)
            r8 = 2
            java.lang.Object r8 = r1.get(r8)
            java.lang.String r8 = (java.lang.String) r8
            java.lang.String r8 = Gj.B.m0(r4, r8)
            r9 = 3
            java.lang.Object r1 = r1.get(r9)
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r1 = Gj.B.m0(r4, r1)
            r6.<init>(r0, r7, r8, r1)
            java.lang.Integer r11 = r11.f65767d
            if (r11 == 0) goto L60
            int r11 = r11.intValue()
            java.lang.String r11 = p277n7.a.a(r11)
            java.lang.String r2 = Gj.B.m0(r4, r11)
        L60:
            r7 = r2
            r4 = 0
            r8 = 1
            r9 = 0
            r3.<init>(r4, r5, r6, r7, r8, r9)
            r10.coverArtworkRecipe = r3
            goto L98
        L6a:
            n7.a$b r1 = n7.a.b.EXPRESSION_0
            int r1 = r1.a()
            if (r0 != r1) goto L96
            java.util.List<java.lang.String> r11 = r11.f65772i
            if (r11 == 0) goto L86
            com.apple.android.music.model.CoverArtworkRecipe r0 = new com.apple.android.music.model.CoverArtworkRecipe
            r3 = 0
            r4 = 0
            java.lang.String r1 = "0.0"
            r2 = 0
            r5 = 12
            r6 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r10.coverArtworkRecipe = r0
            goto L98
        L86:
            com.apple.android.music.model.CoverArtworkRecipe r1 = new com.apple.android.music.model.CoverArtworkRecipe
            r4 = 0
            r5 = 0
            java.lang.String r2 = "0.1"
            r3 = 0
            r6 = 12
            r7 = 0
            r1.<init>(r2, r3, r4, r5, r6, r7)
            r10.coverArtworkRecipe = r1
            goto L98
        L96:
            r10.coverArtworkRecipe = r2
        L98:
            com.apple.android.music.model.CoverArtworkRecipe r11 = r10.coverArtworkRecipe
            java.util.Objects.toString(r11)
            com.apple.android.music.model.CoverArtworkRecipe r11 = r10.coverArtworkRecipe
            if (r11 == 0) goto La8
            J9.a r10 = r10.playlistEditSession
            if (r10 == 0) goto La8
            r10.w(r11)
        La8:
            return
    }

    private final void savePlaylistPublicState() {
            r1 = this;
            z0.t0<java.lang.Boolean> r0 = r1.playlistPublicSwitchState
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            J9.a r1 = r1.playlistEditSession
            if (r1 == 0) goto L13
            r1.makePlaylistVisible(r0)
        L13:
            return
    }

    private static final void sessionObserver$lambda$2(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r9, com.apple.android.medialibrary.playlist.events.f r10) {
            java.util.Objects.toString(r10)
            boolean r0 = r10 instanceof com.apple.android.medialibrary.playlist.events.d
            r1 = 3
            r2 = 0
            if (r0 == 0) goto L16
            u3.a r10 = androidx.lifecycle.c0.a(r9)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$n r0 = new com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$n
            r0.<init>(r9, r2)
            Nj.C1699g.c(r10, r2, r2, r0, r1)
            return
        L16:
            boolean r0 = r10 instanceof G9.t
            if (r0 == 0) goto L15e
            Qj.j0<java.lang.String> r0 = r9._rationaleState
            r3 = r10
            G9.t r3 = (G9.t) r3
            java.lang.String r4 = r3.f5226e
            r0.setValue(r4)
            Qj.j0<K6.b> r0 = r9._safetyMessage
            K6.b r4 = r3.f5228g
            r0.setValue(r4)
            K9.b r0 = r3.f5223b
            java.util.Objects.toString(r0)
            Qj.j0<java.lang.String> r4 = r9._titleToShow
            java.lang.Object r4 = r4.getValue()
            J9.a r5 = r9.playlistEditSession
            if (r5 == 0) goto L3f
            java.lang.String r5 = r5.s()
            goto L40
        L3f:
            r5 = r2
        L40:
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L5d
            Qj.j0<java.lang.String> r4 = r9._titleToShow
            J9.a r5 = r9.playlistEditSession
            if (r5 == 0) goto L52
            java.lang.String r5 = r5.s()
            if (r5 != 0) goto L5a
        L52:
            Qj.j0<java.lang.String> r5 = r9._titleToShow
            java.lang.Object r5 = r5.getValue()
            java.lang.String r5 = (java.lang.String) r5
        L5a:
            r4.setValue(r5)
        L5d:
            int[] r4 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.b.f39446a
            int r0 = r0.ordinal()
            r0 = r4[r0]
            java.lang.String r4 = r3.f5227f
            java.lang.String r5 = "_"
            r6 = 0
            switch(r0) {
                case 1: goto L115;
                case 2: goto Lf6;
                case 3: goto Ld7;
                case 4: goto La2;
                case 5: goto L90;
                case 6: goto L73;
                default: goto L6d;
            }
        L6d:
            ai.n r9 = new ai.n
            r9.<init>()
            throw r9
        L73:
            Qj.j0<java.lang.String> r10 = r9._anthemUpdate
            long r0 = java.lang.System.currentTimeMillis()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r4)
            r2.append(r5)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r10.setValue(r0)
            goto L154
        L90:
            java.util.ArrayList<com.apple.android.music.mediaapi.models.anthem.Edits> r10 = r3.f5225d
            r9.anthemSuggestions = r10
            u3.a r10 = androidx.lifecycle.c0.a(r9)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$o r0 = new com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$o
            r0.<init>(r9, r2)
            Nj.C1699g.c(r10, r2, r2, r0, r1)
            goto L154
        La2:
            J9.a r0 = r9.playlistEditSession
            if (r0 == 0) goto La9
            r0.numOfItems()
        La9:
            z0.t0<java.lang.String> r0 = r9.loadingText
            java.util.Objects.toString(r10)
            java.util.Objects.toString(r0)
            Qj.j0<java.lang.String> r10 = r9._anthemUpdate
            long r0 = java.lang.System.currentTimeMillis()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r4)
            r3.append(r5)
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            r10.setValue(r0)
            z0.t0<java.lang.String> r10 = r9.loadingText
            r10.setValue(r2)
            r10 = 1
            updateEditStateOnQueryProcessingEvent$default(r9, r6, r10, r10, r2)
            goto L154
        Ld7:
            Qj.j0<java.lang.String> r10 = r9._anthemUpdate
            long r7 = java.lang.System.currentTimeMillis()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r4)
            r0.append(r5)
            r0.append(r7)
            java.lang.String r0 = r0.toString()
            r10.setValue(r0)
            updateEditStateOnQueryProcessingEvent$default(r9, r6, r6, r1, r2)
            goto L154
        Lf6:
            Qj.j0<java.lang.String> r10 = r9._anthemUpdate
            long r7 = java.lang.System.currentTimeMillis()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r4)
            r0.append(r5)
            r0.append(r7)
            java.lang.String r0 = r0.toString()
            r10.setValue(r0)
            updateEditStateOnQueryProcessingEvent$default(r9, r6, r6, r1, r2)
            goto L154
        L115:
            M0.q<w7.f> r10 = r9.ideasList
            java.util.List<G9.c> r0 = r3.f5224c
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r1 = new java.util.ArrayList
            r3 = 10
            int r3 = p042bi.p.A(r0, r3)
            r1.<init>(r3)
            java.util.Iterator r0 = r0.iterator()
        L12a:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L151
            java.lang.Object r3 = r0.next()
            int r4 = r6 + 1
            if (r6 < 0) goto L14d
            G9.c r3 = (G9.c) r3
            w7.f r5 = new w7.f
            java.lang.String r7 = r3.f5150a
            com.apple.android.music.collection.mediaapi.viewmodel.o r8 = new com.apple.android.music.collection.mediaapi.viewmodel.o
            r8.<init>(r9, r3, r6)
            java.lang.String r3 = r3.f5151b
            r5.<init>(r7, r3, r8)
            r1.add(r5)
            r6 = r4
            goto L12a
        L14d:
            p042bi.o.z()
            throw r2
        L151:
            r10.addAll(r1)
        L154:
            Qj.x0<java.lang.String> r9 = r9.rationaleState
            java.lang.Object r9 = r9.getValue()
            java.util.Objects.toString(r9)
            return
        L15e:
            boolean r0 = r10 instanceof com.apple.android.medialibrary.playlist.events.b
            if (r0 == 0) goto L18d
            r0 = r10
            com.apple.android.medialibrary.playlist.events.b r0 = (com.apple.android.medialibrary.playlist.events.b) r0
            K6.a r1 = r0.f37811c
            java.util.Objects.toString(r1)
            com.apple.android.music.collection.mediaapi.viewmodel.j r1 = com.apple.android.music.collection.mediaapi.viewmodel.j.ERROR
            r9.setEditState(r1)
            z0.t0<java.lang.String> r1 = r9.loadingText
            r1.setValue(r2)
            Qj.j0<K6.b> r1 = r9._safetyMessage
            r1.setValue(r2)
            Qj.j0<K6.b> r1 = r9._safetyMessage
            java.lang.Object r1 = r1.getValue()
            if (r1 != 0) goto L186
            Qj.j0<com.apple.android.medialibrary.playlist.events.b> r1 = r9._errorEventFlow
            r1.setValue(r10)
        L186:
            Qj.j0<java.lang.String> r9 = r9._rationaleState
            java.lang.String r10 = r0.f37810b
            r9.setValue(r10)
        L18d:
            return
    }

    private static final kotlin.Unit sessionObserver$lambda$2$lambda$1$lambda$0(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r8, G9.c r9, int r10) {
            java.lang.String r1 = r9.f5151b
            java.lang.Integer r4 = java.lang.Integer.valueOf(r10)
            r6 = 20
            r7 = 0
            java.lang.String r2 = r9.f5150a
            r3 = 0
            r5 = 0
            r0 = r8
            doAnthemQuery$default(r0, r1, r2, r3, r4, r5, r6, r7)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }

    private final void setFirstTrackArtwork(java.lang.String r2) {
            r1 = this;
            if (r2 == 0) goto L13
            z0.t0<java.lang.String> r0 = r1.firstTrackArtwork
            java.lang.Object r0 = r0.getValue()
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L13
            z0.t0<java.lang.String> r1 = r1.firstTrackArtwork
            r1.setValue(r2)
        L13:
            return
    }

    private final void setGenerationLoadingMessage(java.lang.String r1) {
            r0 = this;
            Qj.j0<java.lang.String> r0 = r0._generationMessage
            r0.setValue(r1)
            return
    }

    private final void startGeneratingLoadingMessages() {
            r4 = this;
            Nj.r0 r0 = r4.generationMessageJob
            r1 = 0
            if (r0 == 0) goto L8
            r0.a(r1)
        L8:
            u3.a r0 = androidx.lifecycle.c0.a(r4)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$r r2 = new com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$r
            r2.<init>(r4, r1)
            r3 = 3
            Nj.J0 r0 = Nj.C1699g.c(r0, r1, r1, r2, r3)
            r4.generationMessageJob = r0
            return
    }

    private final void updateCustomArtworkInPlaylistSession(android.net.Uri r3) {
            r2 = this;
            java.lang.String r0 = android.os.Environment.getExternalStorageState()
            java.lang.String r1 = "mounted"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L2a
            java.lang.String r0 = r3.getPath()
            if (r0 == 0) goto L2a
            java.io.File r1 = new java.io.File
            r1.<init>(r0)
            boolean r0 = r1.exists()
            if (r0 == 0) goto L2a
            J9.a r2 = r2.playlistEditSession
            if (r2 == 0) goto L2a
            J6.f$a r0 = J6.f.a.PLAYLIST_ARTWORK_URL
            java.lang.String r3 = r3.toString()
            r2.setPlaylistProperty(r0, r3)
        L2a:
            return
    }

    private final void updateEditStateOnQueryProcessingEvent(boolean r9, boolean r10) {
            r8 = this;
            J9.a r0 = r8.playlistEditSession
            if (r0 == 0) goto L9
            int r0 = r0.numOfItems()
            goto La
        L9:
            r0 = 0
        La:
            Qj.j0<com.apple.android.music.collection.mediaapi.viewmodel.j> r1 = r8._editState
            java.lang.Object r1 = r1.getValue()
            com.apple.android.music.collection.mediaapi.viewmodel.j r1 = (com.apple.android.music.collection.mediaapi.viewmodel.j) r1
            java.util.Objects.toString(r1)
            if (r0 != 0) goto L1a
            com.apple.android.music.collection.mediaapi.viewmodel.j r9 = com.apple.android.music.collection.mediaapi.viewmodel.j.IDLE
            goto L49
        L1a:
            com.apple.android.music.collection.mediaapi.viewmodel.j r0 = com.apple.android.music.collection.mediaapi.viewmodel.j.GENERATING
            if (r1 != r0) goto L23
            if (r10 == 0) goto L23
            com.apple.android.music.collection.mediaapi.viewmodel.j r9 = com.apple.android.music.collection.mediaapi.viewmodel.j.GENERATED_TRACKS_LOADED
            goto L49
        L23:
            com.apple.android.music.collection.mediaapi.viewmodel.j r10 = com.apple.android.music.collection.mediaapi.viewmodel.j.GENERATED_TRACKS_LOADED
            if (r1 != r10) goto L2c
            if (r9 != 0) goto L2c
            com.apple.android.music.collection.mediaapi.viewmodel.j r9 = com.apple.android.music.collection.mediaapi.viewmodel.j.LOADED
            goto L49
        L2c:
            com.apple.android.music.collection.mediaapi.viewmodel.j r2 = com.apple.android.music.collection.mediaapi.viewmodel.j.REFINING
            com.apple.android.music.collection.mediaapi.viewmodel.j r3 = com.apple.android.music.collection.mediaapi.viewmodel.j.IDLE
            com.apple.android.music.collection.mediaapi.viewmodel.j r4 = com.apple.android.music.collection.mediaapi.viewmodel.j.PRE_INPUT
            com.apple.android.music.collection.mediaapi.viewmodel.j r5 = com.apple.android.music.collection.mediaapi.viewmodel.j.INPUT
            com.apple.android.music.collection.mediaapi.viewmodel.j r6 = com.apple.android.music.collection.mediaapi.viewmodel.j.LOADED
            com.apple.android.music.collection.mediaapi.viewmodel.j r7 = com.apple.android.music.collection.mediaapi.viewmodel.j.ERROR
            com.apple.android.music.collection.mediaapi.viewmodel.j[] r9 = new com.apple.android.music.collection.mediaapi.viewmodel.j[]{r2, r3, r4, r5, r6, r7}
            java.util.Set r9 = p042bi.n.q0(r9)
            boolean r9 = r9.contains(r1)
            if (r9 == 0) goto L48
            r9 = r6
            goto L49
        L48:
            r9 = r1
        L49:
            if (r9 == r1) goto L54
            java.util.Objects.toString(r1)
            java.util.Objects.toString(r9)
            r8.setEditState(r9)
        L54:
            return
    }

    public static /* synthetic */ void updateEditStateOnQueryProcessingEvent$default(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r0, boolean r1, boolean r2, int r3, java.lang.Object r4) {
            r4 = r3 & 1
            if (r4 == 0) goto L5
            r1 = 1
        L5:
            r3 = r3 & 2
            if (r3 == 0) goto La
            r2 = 0
        La:
            r0.updateEditStateOnQueryProcessingEvent(r1, r2)
            return
    }

    private final void updateEditStateOnQuerySubmissionEvent() {
            r1 = this;
            r1.isEmpty()
            boolean r0 = r1.isEmpty()
            if (r0 == 0) goto Lf
            com.apple.android.music.collection.mediaapi.viewmodel.j r0 = com.apple.android.music.collection.mediaapi.viewmodel.j.GENERATING
            r1.setEditState(r0)
            return
        Lf:
            com.apple.android.music.collection.mediaapi.viewmodel.j r0 = com.apple.android.music.collection.mediaapi.viewmodel.j.REFINING
            r1.setEditState(r0)
            return
    }

    public final void clearSelectedIdsForDeletion() {
            r1 = this;
            java.util.List<java.lang.Integer> r0 = r1.indicesSelectedForDeletion
            r0.clear()
            Qj.j0<java.lang.Integer> r1 = r1.numTrackSelectedForDeletion
            r0 = 0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1.setValue(r0)
            return
    }

    public final void doAnthemQuery(java.lang.String r9, java.lang.String r10, K9.a r11, java.lang.Integer r12, p308oi.a<kotlin.Unit> r13) {
            r8 = this;
            java.lang.String r0 = "action"
            kotlin.jvm.internal.l.g(r11, r0)
            mb.a r0 = p080dc.d.a()
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r1 = com.apple.android.music.AppleMusicApplication.a.a()
            boolean r0 = r0.g(r1)
            if (r0 != 0) goto L24
            Qj.j0<com.apple.android.medialibrary.playlist.events.b> r8 = r8._errorEventFlow
            com.apple.android.medialibrary.playlist.events.b r9 = new com.apple.android.medialibrary.playlist.events.b
            K6.a r10 = K6.a.ANTHEM_NETWORK
            java.lang.String r11 = "client_network"
            r9.<init>(r10, r11)
            r8.setValue(r9)
            return
        L24:
            K9.a r0 = K9.a.REFRESH
            if (r11 != r0) goto L44
            J9.a r0 = r8.playlistEditSession
            if (r0 == 0) goto L31
            int r0 = r0.numOfItems()
            goto L32
        L31:
            r0 = 0
        L32:
            r1 = 1
            if (r0 >= r1) goto L44
            com.apple.android.medialibrary.playlist.events.b r9 = new com.apple.android.medialibrary.playlist.events.b
            K6.a r10 = K6.a.ANTHEM_QUICK_ACTION_REFRESH
            java.lang.String r11 = "no_min_count_to_refresh"
            r9.<init>(r10, r11)
            Qj.j0<com.apple.android.medialibrary.playlist.events.b> r8 = r8._errorEventFlow
            r8.setValue(r9)
            return
        L44:
            ja.c r0 = p202ja.C5107c.f60731a
            r0.getClass()
            ja.E0 r0 = p202ja.C5107c.f()
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            O2.e$a<java.lang.Boolean> r2 = p202ja.C5107c.f60707C
            r0.h(r2, r1)
            z0.t0<java.lang.String> r0 = r8.loadingText
            r0.setValue(r10)
            Qj.j0<K6.b> r0 = r8._safetyMessage
            r1 = 0
            r0.setValue(r1)
            if (r13 == 0) goto L64
            r13.invoke()
        L64:
            z0.t0<java.lang.String> r13 = r8.loadingText
            java.lang.Object r13 = r13.getValue()
            java.util.Objects.toString(r13)
            u3.a r13 = androidx.lifecycle.c0.a(r8)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$c r2 = new com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$c
            r7 = 0
            r6 = r8
            r3 = r9
            r5 = r10
            r4 = r11
            r2.<init>(r3, r4, r5, r6, r7)
            r8 = 3
            Nj.C1699g.c(r13, r1, r1, r2, r8)
            r6.updateEditStateOnQuerySubmissionEvent()
            Qj.j0<com.apple.android.music.collection.mediaapi.viewmodel.t> r8 = r6._queryEventForMetrics
            com.apple.android.music.collection.mediaapi.viewmodel.t r9 = new com.apple.android.music.collection.mediaapi.viewmodel.t
            r9.<init>(r3, r4, r12)
            r8.setValue(r9)
            return
    }

    public final void endSession() {
            r1 = this;
            androidx.lifecycle.MutableLiveData<J9.a> r0 = r1._endEditSessionLiveData
            J9.a r1 = r1.playlistEditSession
            r0.setValue(r1)
            return
    }

    public final Qj.x0<java.lang.String> getAnthemUpdate() {
            r0 = this;
            Qj.x0<java.lang.String> r0 = r0.anthemUpdate
            return r0
    }

    public final android.app.Application getApp() {
            r0 = this;
            android.app.Application r0 = r0.app
            return r0
    }

    public final Qj.x0<java.util.List<p277n7.a.C0776a>> getArtworkCovers() {
            r0 = this;
            Qj.x0<java.util.List<n7.a$a>> r0 = r0.artworkCovers
            return r0
    }

    public final int getCoverSelected() {
            r0 = this;
            int r0 = r0.coverSelected
            return r0
    }

    public final Qj.x0<Ua.EnumC2454e> getCpuLoadState() {
            r0 = this;
            Qj.x0<Ua.e> r0 = r0.cpuLoadState
            return r0
    }

    public final int getCurrentCoverIndex() {
            r2 = this;
            int r0 = r2.coverSelected
            if (r0 <= 0) goto L5
            return r0
        L5:
            n7.a$d r0 = r2.initState
            n7.a$d r1 = n7.a.d.FOUR_UP
            if (r0 != r1) goto Ld
            r2 = 1
            return r2
        Ld:
            n7.a$d r1 = n7.a.d.GENERATED_ARTWORK
            if (r0 != r1) goto L2f
            int r0 = r2.currentGeneratedArtRecipeId
            n7.a$b r1 = n7.a.b.EXPRESSION_0
            int r1 = r1.a()
            if (r0 == r1) goto L2f
            n7.a r0 = p277n7.a.f65763a
            Qj.j0<java.util.List<n7.a$a>> r1 = r2._artworkCovers
            java.lang.Object r1 = r1.getValue()
            java.util.List r1 = (java.util.List) r1
            int r2 = r2.currentGeneratedArtRecipeId
            r0.getClass()
            int r2 = p277n7.a.c(r2, r1)
            return r2
        L2f:
            r2 = 0
            return r2
    }

    public final Qj.x0<java.lang.Boolean> getData() {
            r0 = this;
            Qj.x0<java.lang.Boolean> r0 = r0.data
            return r0
    }

    public final p277n7.a.C0776a getDefaultCover() {
            r15 = this;
            J9.a r0 = r15.playlistEditSession
            r1 = 0
            if (r0 == 0) goto L1e
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.k(r1)
            if (r0 == 0) goto L1e
            java.lang.Long r2 = r0.getPersistentId()
            if (r2 != 0) goto L15
            r0.getId()
            goto L18
        L15:
            r0.getPersistentId()
        L18:
            java.util.List r0 = p277n7.a.b(r0)
            r15.coversColors = r0
        L1e:
            n7.a r0 = p277n7.a.f65763a
            android.app.Application r2 = r15.app
            android.content.Context r2 = r2.getApplicationContext()
            java.lang.String r3 = "getApplicationContext(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            Qj.j0<java.lang.String> r3 = r15._titleToShow
            java.lang.Object r3 = r3.getValue()
            r5 = r3
            java.lang.String r5 = (java.lang.String) r5
            java.util.List<java.lang.String> r7 = r15.coversColors
            r0.getClass()
            java.lang.String r15 = "colors"
            kotlin.jvm.internal.l.g(r7, r15)
            r15 = r7
            java.util.Collection r15 = (java.util.Collection) r15
            boolean r15 = r15.isEmpty()
            r0 = 0
            if (r15 != 0) goto L68
            fc.d r12 = new fc.d
            r15 = 6
            r12.<init>(r2, r0, r15, r1)
            r12.setIncomingColors(r7)
            n7.a$b r15 = n7.a.b.EXPRESSION_9
            int r6 = r15.a()
            n7.a$a r4 = new n7.a$a
            r15 = -1
            java.lang.Integer r8 = java.lang.Integer.valueOf(r15)
            r11 = 0
            r14 = 880(0x370, float:1.233E-42)
            r9 = 0
            r10 = 0
            r13 = 0
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            return r4
        L68:
            return r0
    }

    public final java.lang.String getDismissDialogTitle() {
            r1 = this;
            Qj.j0<java.lang.String> r1 = r1._titleToShow
            java.lang.Object r1 = r1.getValue()
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            int r0 = r1.length()
            if (r0 != 0) goto L19
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
            r1 = 2132019182(0x7f1407ee, float:1.9676692E38)
            java.lang.String r0 = "getString(...)"
            java.lang.String r1 = J3.r.e(r1, r0)
        L19:
            java.lang.String r1 = (java.lang.String) r1
            return r1
    }

    public final Qj.x0<com.apple.android.music.collection.mediaapi.viewmodel.j> getEditState() {
            r0 = this;
            Qj.x0<com.apple.android.music.collection.mediaapi.viewmodel.j> r0 = r0.editState
            return r0
    }

    public final androidx.lifecycle.H<J9.a> getEndEditSessionLiveData() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<J9.a> r0 = r0._endEditSessionLiveData
            return r0
    }

    public final boolean getEndTriggeredExternally() {
            r0 = this;
            boolean r0 = r0.endTriggeredExternally
            return r0
    }

    public final Qj.x0<com.apple.android.medialibrary.playlist.events.b> getErrorEventFlow() {
            r0 = this;
            Qj.x0<com.apple.android.medialibrary.playlist.events.b> r0 = r0.errorEventFlow
            return r0
    }

    public final p506z0.InterfaceC7000t0<java.lang.String> getFirstTrackArtwork() {
            r0 = this;
            z0.t0<java.lang.String> r0 = r0.firstTrackArtwork
            return r0
    }

    public final Qj.x0<V0.C2558y> getFirstTrackColor() {
            r0 = this;
            Qj.x0<V0.y> r0 = r0.firstTrackColor
            return r0
    }

    public final Qj.x0<java.lang.String> getGenerationMessage() {
            r0 = this;
            Qj.x0<java.lang.String> r0 = r0.generationMessage
            return r0
    }

    public final boolean getHidePublicSwitch() {
            r0 = this;
            ai.k r0 = r0.hidePublicSwitch$delegate
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    public final M0.q<p453w7.C6569f> getIdeasList() {
            r0 = this;
            M0.q<w7.f> r0 = r0.ideasList
            return r0
    }

    /* JADX INFO: renamed from: getInitialBackgroundColor-0d7_KjU, reason: not valid java name */
    public final long m16getInitialBackgroundColor0d7_KjU() {
            r2 = this;
            long r0 = r2.initialBackgroundColor
            return r0
    }

    public final com.apple.android.music.utils.EnumC4181w0 getLaunchMode() {
            r0 = this;
            com.apple.android.music.utils.w0 r0 = r0.launchMode
            return r0
    }

    public final androidx.lifecycle.MutableLiveData<java.lang.String[]> getLiveImageUrls() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.String[]> r0 = r0.liveImageUrls
            return r0
    }

    public final p506z0.InterfaceC7000t0<java.lang.String> getLoadingText() {
            r0 = this;
            z0.t0<java.lang.String> r0 = r0.loadingText
            return r0
    }

    public final java.lang.String getMetricsPageId() {
            r4 = this;
            long r0 = r4.pid
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L16
            com.apple.android.music.mediaapi.models.MediaEntity r4 = r4.playlistBeingEdited
            if (r4 != 0) goto Ld
            goto L16
        Ld:
            if (r4 == 0) goto L14
            java.lang.String r4 = r4.getId()
            return r4
        L14:
            r4 = 0
            return r4
        L16:
            java.lang.String r4 = "NewPlaylist"
            return r4
    }

    public final Qj.x0<java.lang.Boolean> getMotionEnabled() {
            r0 = this;
            Qj.x0<java.lang.Boolean> r0 = r0.motionEnabled
            return r0
    }

    public final java.lang.String getNewDescription() {
            r0 = this;
            java.lang.String r0 = r0.newDescription
            return r0
    }

    public final Qj.x0<java.lang.Integer> getNumOfItemsInSession() {
            r0 = this;
            Qj.x0<java.lang.Integer> r0 = r0.numOfItemsInSession
            return r0
    }

    public final Qj.j0<java.lang.Integer> getNumTrackSelectedForDeletion() {
            r0 = this;
            Qj.j0<java.lang.Integer> r0 = r0.numTrackSelectedForDeletion
            return r0
    }

    public final com.apple.android.music.mediaapi.repository.MediaApiResponse getPageResponse() {
            r0 = this;
            com.apple.android.music.mediaapi.repository.MediaApiResponse r0 = r0.pageResponse
            if (r0 == 0) goto L5
            return r0
        L5:
            java.lang.String r0 = "pageResponse"
            kotlin.jvm.internal.l.m(r0)
            r0 = 0
            throw r0
    }

    public final long getPid() {
            r2 = this;
            long r0 = r2.pid
            return r0
    }

    public final java.lang.Object getPlaylistDuration(kotlin.coroutines.Continuation<? super java.lang.Long> r5) {
            r4 = this;
            boolean r0 = r5 instanceof com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.e
            if (r0 == 0) goto L13
            r0 = r5
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$e r0 = (com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.e) r0
            int r1 = r0.f39459c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f39459c = r1
            goto L18
        L13:
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$e r0 = new com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$e
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.f39457a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f39459c
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r5)
            goto L3f
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            p020ai.r.b(r5)
            J9.a r4 = r4.playlistEditSession
            if (r4 == 0) goto L46
            r0.f39459c = r3
            java.lang.Long r5 = r4.i()
            if (r5 != r1) goto L3f
            return r1
        L3f:
            java.lang.Number r5 = (java.lang.Number) r5
            long r4 = r5.longValue()
            goto L48
        L46:
            r4 = 0
        L48:
            java.lang.Long r0 = new java.lang.Long
            r0.<init>(r4)
            return r0
    }

    public final p506z0.InterfaceC7000t0<java.lang.Boolean> getPlaylistPublicSwitchState() {
            r0 = this;
            z0.t0<java.lang.Boolean> r0 = r0.playlistPublicSwitchState
            return r0
    }

    public final Nj.InterfaceC1721r0 getPlaylistSaveJob() {
            r0 = this;
            Nj.r0 r0 = r0.playlistSaveJob
            return r0
    }

    public final J9.a getPlaylistSession() {
            r0 = this;
            J9.a r0 = r0.playlistEditSession
            return r0
    }

    public final Qj.x0<com.apple.android.music.collection.mediaapi.viewmodel.t> getQueryEventForMetrics() {
            r0 = this;
            Qj.x0<com.apple.android.music.collection.mediaapi.viewmodel.t> r0 = r0.queryEventForMetrics
            return r0
    }

    public final java.util.List<p378s7.z> getQuickActionData(boolean r12) {
            r11 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            com.apple.android.music.storeapi.model.BagConfig r1 = H.C1151a.b()
            r2 = 0
            if (r1 == 0) goto L11
            java.util.List r1 = r1.getDisabledQuickActionsDictionary()
            goto L12
        L11:
            r1 = r2
        L12:
            if (r1 == 0) goto L1d
            int r3 = r1.size()
            r4 = 4
            if (r3 < r4) goto L1d
            goto Ldf
        L1d:
            android.app.Application r3 = r11.app
            android.content.Context r3 = r3.getApplicationContext()
            Sb.n r4 = new Sb.n
            r5 = 1
            r4.<init>(r11, r5)
            java.lang.String r5 = "getString(...)"
            r6 = 1
            if (r1 == 0) goto L3b
            K9.a r7 = K9.a.ADD
            java.lang.String r7 = r7.getTitle()
            boolean r7 = r1.contains(r7)
            if (r7 != r6) goto L3b
            goto L52
        L3b:
            s7.z r7 = new s7.z
            r8 = 2132019271(0x7f140847, float:1.9676872E38)
            java.lang.String r8 = r3.getString(r8)
            kotlin.jvm.internal.l.f(r8, r5)
            r9 = 2131232735(0x7f0807df, float:1.8081588E38)
            K9.a r10 = K9.a.ADD
            r7.<init>(r8, r9, r10, r4)
            r0.add(r7)
        L52:
            if (r1 == 0) goto L61
            K9.a r7 = K9.a.REFRESH
            java.lang.String r7 = r7.getTitle()
            boolean r7 = r1.contains(r7)
            if (r7 != r6) goto L61
            goto L78
        L61:
            s7.z r7 = new s7.z
            r8 = 2132019273(0x7f140849, float:1.9676876E38)
            java.lang.String r8 = r3.getString(r8)
            kotlin.jvm.internal.l.f(r8, r5)
            r9 = 2131232736(0x7f0807e0, float:1.808159E38)
            K9.a r10 = K9.a.REFRESH
            r7.<init>(r8, r9, r10, r4)
            r0.add(r7)
        L78:
            r7 = 0
            if (r1 == 0) goto L88
            K9.a r8 = K9.a.REORDER
            java.lang.String r8 = r8.getTitle()
            boolean r8 = r1.contains(r8)
            if (r8 != r6) goto L88
            goto Lac
        L88:
            s7.z r8 = new s7.z
            r9 = 2132019275(0x7f14084b, float:1.967688E38)
            java.lang.String r9 = r3.getString(r9)
            kotlin.jvm.internal.l.f(r9, r5)
            K9.a r5 = K9.a.REORDER
            J9.a r11 = r11.playlistEditSession
            if (r11 == 0) goto L9f
            int r11 = r11.numOfItems()
            goto La0
        L9f:
            r11 = r7
        La0:
            if (r11 <= r6) goto La3
            r2 = r4
        La3:
            r11 = 2131232670(0x7f08079e, float:1.8081456E38)
            r8.<init>(r9, r11, r5, r2)
            r0.add(r8)
        Lac:
            if (r1 == 0) goto Lbb
            K9.a r11 = K9.a.TITLE
            java.lang.String r11 = r11.getTitle()
            boolean r11 = r1.contains(r11)
            if (r11 != r6) goto Lbb
            goto Lbc
        Lbb:
            r6 = r7
        Lbc:
            if (r6 != 0) goto Ldf
            s7.z r11 = new s7.z
            if (r12 == 0) goto Lca
            r12 = 2132019272(0x7f140848, float:1.9676874E38)
            java.lang.String r12 = r3.getString(r12)
            goto Ld1
        Lca:
            r12 = 2132019274(0x7f14084a, float:1.9676878E38)
            java.lang.String r12 = r3.getString(r12)
        Ld1:
            kotlin.jvm.internal.l.d(r12)
            r1 = 2131232669(0x7f08079d, float:1.8081454E38)
            K9.a r2 = K9.a.TITLE
            r11.<init>(r12, r1, r2, r4)
            r0.add(r11)
        Ldf:
            return r0
    }

    public final Qj.x0<java.lang.String> getRationaleState() {
            r0 = this;
            Qj.x0<java.lang.String> r0 = r0.rationaleState
            return r0
    }

    public final java.lang.String getRevisionId() {
            r0 = this;
            J9.a r0 = r0.playlistEditSession
            if (r0 == 0) goto L9
            java.lang.String r0 = r0.h()
            return r0
        L9:
            r0 = 0
            return r0
    }

    public final Qj.x0<K6.b> getSafetyMessage() {
            r0 = this;
            Qj.x0<K6.b> r0 = r0.safetyMessage
            return r0
    }

    public final java.lang.String getSessionId() {
            r0 = this;
            J9.a r0 = r0.playlistEditSession
            if (r0 == 0) goto L9
            java.lang.String r0 = r0.d()
            return r0
        L9:
            r0 = 0
            return r0
    }

    public final Qj.x0<Ta.n0> getShaderState() {
            r0 = this;
            Qj.x0<Ta.n0> r0 = r0.shaderState
            return r0
    }

    public final androidx.lifecycle.H<J9.a> getStartEditSessionLiveData() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<J9.a> r0 = r0._startEditSessionLiveData
            return r0
    }

    public final androidx.lifecycle.H<java.util.List<com.apple.android.music.mediaapi.models.MediaEntity>> getSuggestedSongs(boolean r11) {
            r10 = this;
            com.apple.android.music.collection.mediaapi.viewmodel.z r0 = r10.suggestedSongsRepo
            if (r0 != 0) goto L13
            com.apple.android.music.collection.mediaapi.viewmodel.z r0 = new com.apple.android.music.collection.mediaapi.viewmodel.z
            u3.a r1 = androidx.lifecycle.c0.a(r10)
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r10.playlistBeingEdited
            J9.a r3 = r10.playlistEditSession
            r0.<init>(r1, r2, r3)
            r10.suggestedSongsRepo = r0
        L13:
            r0 = 0
            if (r11 == 0) goto L23
            u3.a r1 = androidx.lifecycle.c0.a(r10)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$f r2 = new com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$f
            r2.<init>(r10, r0)
            r3 = 3
            Nj.C1699g.c(r1, r0, r0, r2, r3)
        L23:
            com.apple.android.music.collection.mediaapi.viewmodel.z r5 = r10.suggestedSongsRepo
            kotlin.jvm.internal.l.d(r5)
            kotlin.Pair r10 = new kotlin.Pair
            java.lang.String r1 = "limit"
            java.lang.String r2 = "25"
            r10.<init>(r1, r2)
            kotlin.Pair r1 = new kotlin.Pair
            java.lang.String r2 = "types"
            java.lang.String r3 = "songs"
            r1.<init>(r2, r3)
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.String r3 = "contexts"
            java.lang.String r4 = "playlist-suggested-songs"
            r2.<init>(r3, r4)
            kotlin.Pair r3 = new kotlin.Pair
            java.lang.String r4 = "platform"
            java.lang.String r6 = "android"
            r3.<init>(r4, r6)
            kotlin.Pair[] r10 = new kotlin.Pair[]{r10, r1, r2, r3}
            java.util.LinkedHashMap r6 = p042bi.H.t(r10)
            androidx.lifecycle.MutableLiveData r10 = r5.a()
            java.lang.Object r10 = r10.getValue()
            if (r10 == 0) goto L65
            if (r11 != 0) goto L65
            androidx.lifecycle.MutableLiveData r10 = r5.a()
            return r10
        L65:
            com.apple.android.music.mediaapi.models.MediaEntity r10 = r5.f39663b
            if (r10 == 0) goto L6e
            java.lang.String r1 = r10.getUniversalCloudLibraryId()
            goto L6f
        L6e:
            r1 = r0
        L6f:
            if (r10 == 0) goto L87
            com.apple.android.music.mediaapi.models.internals.Attributes r10 = r10.getAttributes()
            if (r10 == 0) goto L87
            java.lang.String r10 = r10.getName()
            if (r10 == 0) goto L87
            int r2 = r10.length()
            if (r2 <= 0) goto L84
            goto L85
        L84:
            r10 = r0
        L85:
            if (r10 != 0) goto L89
        L87:
            java.lang.String r10 = " "
        L89:
            com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData r2 = r5.f39666e
            if (r2 != 0) goto L9b
            com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData r2 = new com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData
            com.apple.android.music.mediaapi.network.adapters.TargetContent r3 = new com.apple.android.music.mediaapi.network.adapters.TargetContent
            java.lang.String r4 = "playlists"
            r3.<init>(r1, r4)
            r2.<init>(r10, r3)
            r5.f39666e = r2
        L9b:
            com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData r10 = r5.f39666e
            if (r10 == 0) goto Lc7
            java.lang.String r10 = r10.getRequestBodyWithImpressions()
            if (r10 == 0) goto Lc7
            java.util.regex.Pattern r1 = jk.w.f61470e
            java.lang.String r1 = "application/json"
            jk.w r1 = jk.w.a.b(r1)
            jk.B r7 = jk.C.a.b(r10, r1)
            Xj.c r10 = Nj.Y.f13596a
            Xj.b r10 = Xj.b.f26480b
            com.apple.android.music.collection.mediaapi.viewmodel.y r4 = new com.apple.android.music.collection.mediaapi.viewmodel.y
            r9 = 0
            r8 = r11
            r4.<init>(r5, r6, r7, r8, r9)
            u3.a r11 = r5.f39662a
            r1 = 2
            Nj.C1699g.c(r11, r10, r0, r4, r1)
            androidx.lifecycle.MutableLiveData r10 = r5.a()
            return r10
        Lc7:
            androidx.lifecycle.MutableLiveData r10 = r5.a()
            return r10
    }

    public final Qj.n0<com.apple.android.music.mediaapi.models.MediaEntity> getSuggestedSongsMetrics() {
            r0 = this;
            Qj.n0<com.apple.android.music.mediaapi.models.MediaEntity> r0 = r0.suggestedSongsMetrics
            return r0
    }

    public final Qj.x0<java.lang.String> getTitleToShow() {
            r0 = this;
            Qj.x0<java.lang.String> r0 = r0.titleToShow
            return r0
    }

    public final Qj.x0<java.lang.Integer> getTypingSpeed() {
            r0 = this;
            Qj.x0<java.lang.Integer> r0 = r0.typingSpeed
            return r0
    }

    public final void goToEditCoverFragment(android.content.Context r3) {
            r2 = this;
            java.lang.String r2 = "context"
            kotlin.jvm.internal.l.g(r3, r2)
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
            com.apple.android.music.utils.w0 r0 = com.apple.android.music.utils.EnumC4181w0.COVER_ONLY
            com.apple.android.music.utils.ExtensionsKt.k(r2, r0)
            java.lang.String r0 = "intent_destination_id"
            r1 = 2131362547(0x7f0a02f3, float:1.8344878E38)
            int r0 = r2.getInt(r0, r1)
            r1 = 0
            M9.p.c(r3, r0, r2, r1)
            return
    }

    public final boolean hideUndoRedoButtons() {
            r3 = this;
            Qj.x0<java.lang.Integer> r0 = r3.numOfItemsInSession
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            r1 = 0
            if (r0 > 0) goto L3f
            J9.a r0 = r3.playlistEditSession
            if (r0 == 0) goto L18
            int r0 = r0.numOfItems()
            goto L19
        L18:
            r0 = r1
        L19:
            if (r0 > 0) goto L3f
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r3.playlistBeingEdited
            if (r0 != 0) goto L3f
            J9.a r0 = r3.playlistEditSession
            r2 = 1
            if (r0 == 0) goto L2c
            boolean r0 = r0.B()
            if (r0 != 0) goto L2c
            r0 = r2
            goto L2d
        L2c:
            r0 = r1
        L2d:
            if (r0 == 0) goto L3f
            J9.a r3 = r3.playlistEditSession
            if (r3 == 0) goto L3b
            boolean r3 = r3.p()
            if (r3 != 0) goto L3b
            r3 = r2
            goto L3c
        L3b:
            r3 = r1
        L3c:
            if (r3 == 0) goto L3f
            return r2
        L3f:
            return r1
    }

    public final boolean isAnthemEnabled() {
            r0 = this;
            com.apple.android.music.storeapi.model.BagConfig r0 = H.C1151a.b()
            if (r0 == 0) goto L1a
            boolean r0 = r0.isAnthemEnabled()
            if (r0 == 0) goto L1a
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            boolean r0 = com.apple.android.music.utils.C4153i.y(r0)
            if (r0 != 0) goto L1a
            r0 = 1
            return r0
        L1a:
            r0 = 0
            return r0
    }

    public final boolean isEditMetaDataOnly() {
            r0 = this;
            boolean r0 = r0.isEditMetaDataOnly
            return r0
    }

    public final boolean isEmpty() {
            r0 = this;
            Qj.x0<java.lang.Integer> r0 = r0.numOfItemsInSession
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            if (r0 != 0) goto L10
            r0 = 1
            return r0
        L10:
            r0 = 0
            return r0
    }

    public final boolean isEmptyState(p506z0.InterfaceC6988n r1, int r2) {
            r0 = this;
            r2 = 1679005123(0x641395c3, float:1.0889851E22)
            r1.P(r2)
            Qj.x0<java.lang.Integer> r0 = r0.numOfItemsInSession
            z0.t0 r0 = C4.f.c(r0, r1)
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            if (r0 != 0) goto L1a
            r0 = 1
            goto L1b
        L1a:
            r0 = 0
        L1b:
            r1.J()
            return r0
    }

    public final boolean isFeatureInBeta() {
            r2 = this;
            com.apple.android.music.storeapi.model.BagConfig r2 = H.C1151a.b()
            r0 = 0
            if (r2 == 0) goto Lf
            boolean r2 = r2.isPlaylistEditFeatureInBeta()
            r1 = 1
            if (r2 != r1) goto Lf
            r0 = r1
        Lf:
            return r0
    }

    public final boolean isNewPlaylist() {
            r0 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.playlistBeingEdited
            if (r0 != 0) goto L6
            r0 = 1
            return r0
        L6:
            r0 = 0
            return r0
    }

    public final boolean isPlaylistCollaborated() {
            r0 = this;
            boolean r0 = r0.isCollaboratedPlaylist
            return r0
    }

    public final boolean isPlaylistCollaborator() {
            r1 = this;
            boolean r0 = r1.isCollaboratedPlaylist
            if (r0 == 0) goto L10
            int r1 = r1.containerCollaboratorStatus
            B6.a r0 = B6.a.ActiveCollaborator
            int r0 = r0.a()
            if (r1 != r0) goto L10
            r1 = 1
            return r1
        L10:
            r1 = 0
            return r1
    }

    public final boolean isPlaylistHost() {
            r1 = this;
            int r1 = r1.containerCollaboratorStatus
            B6.a r0 = B6.a.Host
            int r0 = r0.a()
            if (r1 != r0) goto Lc
            r1 = 1
            return r1
        Lc:
            r1 = 0
            return r1
    }

    public final boolean isTrackSelectedForDeletion(int r1) {
            r0 = this;
            java.util.List<java.lang.Integer> r0 = r0.indicesSelectedForDeletion
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            boolean r0 = r0.contains(r1)
            return r0
    }

    public final void moveItem(int r1, int r2) {
            r0 = this;
            J9.a r0 = r0.playlistEditSession
            if (r0 == 0) goto L7
            r0.moveItemToIdx(r1, r2)
        L7:
            return
    }

    @Override // androidx.lifecycle.b0
    public void onCleared() {
            r1 = this;
            J9.a r0 = r1.playlistEditSession
            if (r0 == 0) goto Lf
            androidx.lifecycle.MutableLiveData r0 = r0.sessionLiveData()
            if (r0 == 0) goto Lf
            androidx.lifecycle.K<com.apple.android.medialibrary.playlist.events.f> r1 = r1.sessionObserver
            r0.removeObserver(r1)
        Lf:
            return
    }

    public final void onEditTextFocusChanged(boolean r7) {
            r6 = this;
            Qj.x0<com.apple.android.music.collection.mediaapi.viewmodel.j> r0 = r6.editState
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.collection.mediaapi.viewmodel.j r0 = (com.apple.android.music.collection.mediaapi.viewmodel.j) r0
            boolean r1 = r6.isEmpty()
            java.util.Objects.toString(r0)
            com.apple.android.music.collection.mediaapi.viewmodel.j r2 = com.apple.android.music.collection.mediaapi.viewmodel.j.IDLE
            com.apple.android.music.collection.mediaapi.viewmodel.j r3 = com.apple.android.music.collection.mediaapi.viewmodel.j.PRE_INPUT
            com.apple.android.music.collection.mediaapi.viewmodel.j r4 = com.apple.android.music.collection.mediaapi.viewmodel.j.INPUT
            com.apple.android.music.collection.mediaapi.viewmodel.j[] r5 = new com.apple.android.music.collection.mediaapi.viewmodel.j[]{r2, r3, r4}
            java.util.Set r5 = p042bi.n.q0(r5)
            boolean r5 = r5.contains(r0)
            if (r1 == 0) goto L35
            if (r5 != 0) goto L26
            goto L35
        L26:
            if (r7 == 0) goto L2a
            r2 = r3
            goto L30
        L2a:
            if (r0 == r3) goto L30
            if (r0 != r4) goto L2f
            goto L30
        L2f:
            r2 = r0
        L30:
            if (r2 == r0) goto L35
            r6.setEditState(r2)
        L35:
            return
    }

    public final void onFirstTrackInfoChanged(p453w7.q0 r5) {
            r4 = this;
            java.lang.String r0 = "trackInfo"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = r5.f80540b
            r4.setFirstTrackArtwork(r0)
            Qj.j0<V0.y> r4 = r4._firstTrackColor
            java.lang.String r5 = r5.f80541c
            if (r5 == 0) goto L15
            long r0 = com.apple.android.music.utils.ExtensionsKt.y(r5)
            goto L17
        L15:
            long r0 = V0.C2558y.f23304b
        L17:
            r5 = 1053609165(0x3ecccccd, float:0.4)
            long r0 = V0.C2558y.b(r0, r5)
            long r2 = V0.C2558y.f23304b
            r5 = 1058642330(0x3f19999a, float:0.6)
            long r2 = V0.C2558y.b(r2, r5)
            long r0 = F3.m.A(r0, r2)
            V0.y r5 = new V0.y
            r5.<init>(r0)
            r4.setValue(r5)
            return
    }

    public final Nj.InterfaceC1721r0 onSavePlaylist(java.lang.String r4) {
            r3 = this;
            u3.a r0 = androidx.lifecycle.c0.a(r3)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$k r1 = new com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$k
            r2 = 0
            r1.<init>(r3, r4, r2)
            r4 = 3
            Nj.J0 r4 = Nj.C1699g.c(r0, r2, r2, r1, r4)
            r3.playlistSaveJob = r4
            return r4
    }

    public final void onSuggestedSongClicked(int r5) {
            r4 = this;
            com.apple.android.music.collection.mediaapi.viewmodel.z r0 = r4.suggestedSongsRepo
            r1 = 0
            if (r0 == 0) goto L35
            androidx.lifecycle.MutableLiveData r2 = r0.a()
            java.lang.Object r2 = r2.getValue()
            java.util.List r2 = (java.util.List) r2
            if (r2 == 0) goto L18
            java.util.Collection r2 = (java.util.Collection) r2
            java.util.ArrayList r2 = p042bi.v.O0(r2)
            goto L1d
        L18:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
        L1d:
            int r3 = r2.size()
            if (r5 < r3) goto L24
            goto L35
        L24:
            r2.size()
            java.lang.Object r5 = r2.remove(r5)
            com.apple.android.music.mediaapi.models.MediaEntity r5 = (com.apple.android.music.mediaapi.models.MediaEntity) r5
            androidx.lifecycle.MutableLiveData r0 = r0.a()
            r0.postValue(r2)
            goto L36
        L35:
            r5 = r1
        L36:
            if (r5 == 0) goto L48
            r5.toString()
            u3.a r0 = androidx.lifecycle.c0.a(r4)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$l r2 = new com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$l
            r2.<init>(r4, r5, r1)
            r4 = 3
            Nj.C1699g.c(r0, r1, r1, r2, r4)
        L48:
            return
    }

    public final void playlistDescriptionUpdated(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "description"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.newDescription = r2
            return
    }

    public final void playlistPublicStateUpdated(boolean r1) {
            r0 = this;
            z0.t0<java.lang.Boolean> r0 = r0.playlistPublicSwitchState
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.setValue(r1)
            return
    }

    public final void populateCoversData(boolean r13) {
            r12 = this;
            J9.a r0 = r12.playlistEditSession
            r1 = 0
            if (r0 == 0) goto L11
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.k(r1)
            if (r0 == 0) goto L11
            java.util.List r0 = p277n7.a.b(r0)
            r12.coversColors = r0
        L11:
            java.lang.String r0 = r12.playlistImageUrl
            java.lang.String r2 = "error url"
            r3 = 0
            if (r0 == 0) goto L27
            int r0 = r0.length()
            if (r0 != 0) goto L1f
            goto L27
        L1f:
            java.lang.String r0 = r12.playlistImageUrl
            boolean r0 = kotlin.jvm.internal.l.c(r0, r2)
            if (r0 == 0) goto L47
        L27:
            com.apple.android.music.utils.w0 r0 = r12.launchMode
            com.apple.android.music.utils.w0 r4 = com.apple.android.music.utils.EnumC4181w0.NEW_PLAYLIST
            if (r0 == r4) goto L47
            com.apple.android.music.utils.w0 r4 = com.apple.android.music.utils.EnumC4181w0.NEW_PLAYLIST_WITH_TRACKS
            if (r0 != r4) goto L32
            goto L47
        L32:
            java.util.List<java.lang.String> r0 = r12.playlistImageUrls
            if (r0 == 0) goto L89
            java.lang.Object r0 = p042bi.v.e0(r1, r0)
            java.lang.String r0 = (java.lang.String) r0
            boolean r0 = kotlin.jvm.internal.l.c(r0, r2)
            if (r0 != 0) goto L89
            n7.a$d r0 = n7.a.d.FOUR_UP
            r12.initState = r0
            goto L89
        L47:
            J9.a r0 = r12.playlistEditSession
            if (r0 == 0) goto L56
            com.apple.android.music.model.CoverArtworkRecipe r0 = r0.v()
            if (r0 == 0) goto L56
            java.lang.String r0 = r0.getVersion()
            goto L57
        L56:
            r0 = r3
        L57:
            if (r0 == 0) goto L85
            java.lang.String r1 = "1.0"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L85
            if (r13 == 0) goto L68
            n7.a$d r0 = n7.a.d.CUSTOM_ARTWORK
            r12.initState = r0
            goto L89
        L68:
            J9.a r0 = r12.playlistEditSession
            if (r0 == 0) goto L7d
            com.apple.android.music.model.CoverArtworkRecipe r0 = r0.v()
            if (r0 == 0) goto L7d
            java.lang.Integer r0 = r0.getId()
            if (r0 == 0) goto L7d
            int r0 = r0.intValue()
            goto L7e
        L7d:
            r0 = -1
        L7e:
            r12.currentGeneratedArtRecipeId = r0
            n7.a$d r0 = n7.a.d.GENERATED_ARTWORK
            r12.initState = r0
            goto L89
        L85:
            n7.a$d r0 = n7.a.d.CUSTOM_ARTWORK
            r12.initState = r0
        L89:
            J9.a r0 = r12.playlistEditSession
            if (r0 == 0) goto L93
            J6.f$a r1 = J6.f.a.PLAYLIST_ARTWORK_URL
            java.lang.String r3 = r0.getPlaylistProperty(r1)
        L93:
            if (r13 == 0) goto L96
            goto L9a
        L96:
            java.lang.String r13 = r12.playlistImageUrl
            if (r13 != 0) goto L9c
        L9a:
            r9 = r3
            goto L9d
        L9c:
            r9 = r13
        L9d:
            Qj.j0<java.util.List<n7.a$a>> r13 = r12._artworkCovers
            n7.a r0 = p277n7.a.f65763a
            android.app.Application r1 = r12.app
            android.content.Context r4 = r1.getApplicationContext()
            java.lang.String r1 = "getApplicationContext(...)"
            kotlin.jvm.internal.l.f(r4, r1)
            Qj.j0<java.lang.String> r1 = r12._titleToShow
            java.lang.Object r1 = r1.getValue()
            r5 = r1
            java.lang.String r5 = (java.lang.String) r5
            java.util.List<java.lang.String> r6 = r12.coversColors
            J9.a r7 = r12.playlistEditSession
            n7.a$d r8 = r12.initState
            java.util.List<java.lang.String> r10 = r12.playlistImageUrls
            boolean r11 = r12.isPlaylistCollaborator()
            r0.getClass()
            java.util.ArrayList r0 = p277n7.a.d(r4, r5, r6, r7, r8, r9, r10, r11)
            r13.setValue(r0)
            com.apple.android.music.model.CoverArtworkRecipe r13 = r12.coverArtworkRecipe
            n7.a$d r12 = r12.initState
            java.util.Objects.toString(r13)
            java.util.Objects.toString(r12)
            return
    }

    public final void redo() {
            r3 = this;
            u3.a r0 = androidx.lifecycle.c0.a(r3)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$m r1 = new com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$m
            r2 = 0
            r1.<init>(r3, r2)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
            return
    }

    public final void removeItemAtIndex(int r4) {
            r3 = this;
            J9.a r0 = r3.playlistEditSession
            r1 = 0
            if (r0 == 0) goto La
            int r0 = r0.numOfItems()
            goto Lb
        La:
            r0 = r1
        Lb:
            if (r4 >= r0) goto L28
            J9.a r0 = r3.playlistEditSession
            if (r0 == 0) goto L14
            r0.removeItemAtIdx(r4)
        L14:
            Qj.j0<java.lang.Integer> r0 = r3._numOfItemsInSession
            J9.a r2 = r3.playlistEditSession
            if (r2 == 0) goto L1f
            int r2 = r2.numOfItems()
            goto L20
        L1f:
            r2 = r1
        L20:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0.setValue(r2)
            goto L2f
        L28:
            J9.a r0 = r3.playlistEditSession
            if (r0 == 0) goto L2f
            r0.numOfItems()
        L2f:
            if (r4 != 0) goto L36
            r4 = 3
            r0 = 0
            updateEditStateOnQueryProcessingEvent$default(r3, r1, r1, r4, r0)
        L36:
            return
    }

    public final void removeSelectedTracks() {
            r3 = this;
            java.util.List<java.lang.Integer> r0 = r3.indicesSelectedForDeletion
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.List r0 = p042bi.v.D0(r0)
            bi.J r0 = p042bi.s.F(r0)
            J9.a r1 = r3.playlistEditSession
            if (r1 == 0) goto L13
            r1.q(r0)
        L13:
            Qj.j0<java.lang.Integer> r0 = r3._numOfItemsInSession
            J9.a r1 = r3.playlistEditSession
            r2 = 0
            if (r1 == 0) goto L1f
            int r1 = r1.numOfItems()
            goto L20
        L1f:
            r1 = r2
        L20:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.setValue(r1)
            java.util.List<java.lang.Integer> r0 = r3.indicesSelectedForDeletion
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
            boolean r0 = r0.contains(r1)
            if (r0 == 0) goto L38
            r0 = 3
            r1 = 0
            updateEditStateOnQueryProcessingEvent$default(r3, r2, r2, r0, r1)
        L38:
            java.util.List<java.lang.Integer> r0 = r3.indicesSelectedForDeletion
            r0.clear()
            Qj.j0<java.lang.Integer> r3 = r3.numTrackSelectedForDeletion
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            r3.setValue(r0)
            return
    }

    public final void resetErrorAfterDisplay() {
            r1 = this;
            Qj.j0<com.apple.android.medialibrary.playlist.events.b> r1 = r1._errorEventFlow
            r0 = 0
            r1.setValue(r0)
            return
    }

    public final java.lang.Object savePlaylist(java.lang.Integer r8, boolean r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
            r7 = this;
            if (r9 == 0) goto L5e
            J9.a r9 = r7.playlistEditSession
            if (r9 == 0) goto L11
            Qj.j0<java.lang.String> r0 = r7._titleToShow
            java.lang.Object r0 = r0.getValue()
            java.lang.String r0 = (java.lang.String) r0
            r9.F(r0)
        L11:
            r7.saveDescriptionToPlaylistSession()
            r7.savePlaylistPublicState()
            if (r8 == 0) goto L30
            Qj.x0<java.util.List<n7.a$a>> r9 = r7.artworkCovers
            java.lang.Object r9 = r9.getValue()
            java.util.List r9 = (java.util.List) r9
            if (r9 == 0) goto L2e
            int r8 = r8.intValue()
            java.lang.Object r8 = p042bi.v.e0(r8, r9)
            n7.a$a r8 = (p277n7.a.C0776a) r8
            goto L34
        L2e:
            r8 = 0
            goto L34
        L30:
            n7.a$a r8 = r7.getDefaultCover()
        L34:
            if (r8 == 0) goto L3a
            r7.savePlaylistExpression(r8)
            goto L4e
        L3a:
            J9.a r8 = r7.playlistEditSession
            if (r8 == 0) goto L4e
            com.apple.android.music.model.CoverArtworkRecipe r0 = new com.apple.android.music.model.CoverArtworkRecipe
            r3 = 0
            r4 = 0
            java.lang.String r1 = "0.1"
            r2 = 0
            r5 = 12
            r6 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r8.w(r0)
        L4e:
            J9.a r7 = r7.playlistEditSession
            if (r7 == 0) goto L5e
            java.lang.Object r7 = r7.x(r10)
            fi.a r8 = p129fi.a.COROUTINE_SUSPENDED
            if (r7 != r8) goto L5b
            return r7
        L5b:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L5e:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }

    public final void selectAllForDeletion(boolean r2) {
            r1 = this;
            if (r2 == 0) goto L18
            Qj.x0<java.lang.Integer> r2 = r1.numOfItemsInSession
            java.lang.Object r2 = r2.getValue()
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            r0 = 0
            ui.f r2 = p425ui.j.n(r0, r2)
            java.util.List r2 = p042bi.v.P0(r2)
            goto L1d
        L18:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
        L1d:
            r1.indicesSelectedForDeletion = r2
            Qj.j0<java.lang.Integer> r1 = r1.numTrackSelectedForDeletion
            int r2 = r2.size()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r1.setValue(r2)
            return
    }

    public final void selectTrackIndexForDeletion(boolean r1, int r2) {
            r0 = this;
            if (r1 == 0) goto Lc
            java.util.List<java.lang.Integer> r1 = r0.indicesSelectedForDeletion
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r1.add(r2)
            goto L15
        Lc:
            java.util.List<java.lang.Integer> r1 = r0.indicesSelectedForDeletion
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r1.remove(r2)
        L15:
            Qj.j0<java.lang.Integer> r1 = r0.numTrackSelectedForDeletion
            java.util.List<java.lang.Integer> r0 = r0.indicesSelectedForDeletion
            int r0 = r0.size()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1.setValue(r0)
            return
    }

    public final void setCoverSelected(int r1) {
            r0 = this;
            r0.coverSelected = r1
            return
    }

    public final void setEditMetaDataOnly(boolean r1) {
            r0 = this;
            r0.isEditMetaDataOnly = r1
            return
    }

    public final void setEditState(com.apple.android.music.collection.mediaapi.viewmodel.j r4) {
            r3 = this;
            java.lang.String r0 = "state"
            kotlin.jvm.internal.l.g(r4, r0)
            Qj.x0<com.apple.android.music.collection.mediaapi.viewmodel.j> r0 = r3.editState
            java.lang.Object r0 = r0.getValue()
            if (r4 == r0) goto L23
            r4.toString()
            Qj.j0<com.apple.android.music.collection.mediaapi.viewmodel.j> r0 = r3._editState
            r0.setValue(r4)
            u3.a r0 = androidx.lifecycle.c0.a(r3)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$p r1 = new com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$p
            r2 = 0
            r1.<init>(r3, r4, r2)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
        L23:
            return
    }

    public final void setEndSessionTriggeredExternally(boolean r1) {
            r0 = this;
            r0.endTriggeredExternally = r1
            return
    }

    public final void setEndTriggeredExternally(boolean r1) {
            r0 = this;
            r0.endTriggeredExternally = r1
            return
    }

    public final void setIdeasList(M0.q<p453w7.C6569f> r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.ideasList = r2
            return
    }

    public final void setLaunchMode(com.apple.android.music.utils.EnumC4181w0 r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.launchMode = r2
            return
    }

    public final void setLiveImageUrls(androidx.lifecycle.MutableLiveData<java.lang.String[]> r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.liveImageUrls = r2
            return
    }

    public final void setLoadingText(p506z0.InterfaceC7000t0<java.lang.String> r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.loadingText = r2
            return
    }

    public final void setNewDescription(java.lang.String r1) {
            r0 = this;
            r0.newDescription = r1
            return
    }

    public final void setPageResponse(com.apple.android.music.mediaapi.repository.MediaApiResponse r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.pageResponse = r2
            return
    }

    public final void setPid(long r1) {
            r0 = this;
            r0.pid = r1
            return
    }

    public final void setPlaylistSaveJob(Nj.InterfaceC1721r0 r1) {
            r0 = this;
            r0.playlistSaveJob = r1
            return
    }

    public final void setTitleToShow(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "title"
            kotlin.jvm.internal.l.g(r2, r0)
            Qj.j0<java.lang.String> r1 = r1._titleToShow
            r1.setValue(r2)
            return
    }

    public final void setTypingSpeed(int r3) {
            r2 = this;
            r0 = 0
            r1 = 4
            int r3 = p425ui.j.h(r3, r0, r1)
            Qj.j0<java.lang.Integer> r0 = r2._typingSpeed
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            if (r3 == r0) goto L26
            Qj.j0<java.lang.Integer> r0 = r2._typingSpeed
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r0.setValue(r3)
            Qj.j0<java.lang.Integer> r2 = r2._typingSpeed
            java.lang.Object r2 = r2.getValue()
            java.util.Objects.toString(r2)
        L26:
            return
    }

    public final void startAddMusicMode(android.os.Bundle r7, O4.C1812w r8) {
            r6 = this;
            java.lang.String r0 = "navCtrl"
            kotlin.jvm.internal.l.g(r8, r0)
            if (r7 == 0) goto L10
            android.os.Bundle r7 = r7.deepCopy()
            if (r7 != 0) goto Le
            goto L10
        Le:
            r2 = r7
            goto L16
        L10:
            android.os.Bundle r7 = new android.os.Bundle
            r7.<init>()
            goto Le
        L16:
            java.lang.String r7 = "intent_key_is_dialog_flow"
            r0 = 1
            r2.putBoolean(r7, r0)
            long r0 = r6.getPlaylistPersistentId()
            java.lang.String r7 = "intent_key_edit_playlist_item_id"
            r2.putLong(r7, r0)
            com.apple.android.music.mediaapi.models.MediaEntity r7 = r6.playlistBeingEdited
            if (r7 == 0) goto L3b
            r0 = 0
            r1 = 0
            com.apple.android.music.model.CollectionItemView r7 = r7.toCollectionItemView(r0, r1)
            java.lang.String r0 = "intent_key_edit_playlist_item"
            r2.putSerializable(r0, r7)
            java.lang.String r7 = "intent_key_is_editing_collaboration_playlist"
            boolean r0 = r6.isCollaboratedPlaylist
            r2.putBoolean(r7, r0)
        L3b:
            J9.a r6 = r6.playlistEditSession
            if (r6 == 0) goto L48
            int r6 = r6.numOfItems()
            java.lang.String r7 = "intent_key_playlist_track_count"
            r2.putInt(r7, r6)
        L48:
            r3 = 0
            r4 = 0
            r1 = 2131361879(0x7f0a0057, float:1.8343523E38)
            r5 = 12
            r0 = r8
            M9.p.p(r0, r1, r2, r3, r4, r5)
            return
    }

    public final void undo() {
            r3 = this;
            u3.a r0 = androidx.lifecycle.c0.a(r3)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$s r1 = new com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$s
            r2 = 0
            r1.<init>(r3, r2)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
            return
    }

    public final void updatePlaylistWithCroppedImage(android.net.Uri r6) {
            r5 = this;
            java.lang.String r0 = "customArtworkUri"
            kotlin.jvm.internal.l.g(r6, r0)
            r6.toString()
            r5.updateCustomArtworkInPlaylistSession(r6)
            long r0 = r5.pid
            r2 = 0
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 == 0) goto L3e
            i7.j r2 = p179i7.j.INSTANCE
            r2.s(r0)
            long r0 = r5.pid
            r2.u(r0)
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r5.playlistBeingEdited
            if (r0 == 0) goto L2c
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r0 = r0.getLibraryAttributes()
            if (r0 == 0) goto L2c
            java.lang.String r0 = r0.getFetchableArtworkToken()
            goto L2d
        L2c:
            r0 = 0
        L2d:
            long r3 = r5.pid
            com.apple.android.music.model.ArtworkVariantType r1 = com.apple.android.music.model.ArtworkVariantType.DEFAULT
            java.lang.String r0 = com.apple.android.music.common.N.q(r3, r0, r1)
            if (r0 == 0) goto L3b
            r2.v(r0)
            goto L3e
        L3b:
            C3.C0993k.e()
        L3e:
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r5.playlistBeingEdited
            if (r0 == 0) goto L59
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r0.getAttributes()
            if (r0 == 0) goto L59
            com.apple.android.music.mediaapi.models.internals.Artwork r1 = new com.apple.android.music.mediaapi.models.internals.Artwork
            java.lang.String r6 = r6.toString()
            java.lang.String r2 = "toString(...)"
            kotlin.jvm.internal.l.f(r6, r2)
            r1.<init>(r6)
            r0.setArtwork(r1)
        L59:
            r6 = 1
            r5.populateCoversData(r6)
            return
    }
}
